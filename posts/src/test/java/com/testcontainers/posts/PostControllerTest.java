package com.testcontainers.posts;

import com.testcontainers.posts.model.Post;
import org.junit.jupiter.api.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;

import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class PostControllerTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16.0");

    @Autowired
    RestTestClient restTestClient;

    @Test
    void connectionEstablished() {
        assertThat(postgres.isCreated()).isTrue();
        assertThat(postgres.isRunning()).isTrue();
    }


    @Test
    void shouldFindAllPosts() {
        restTestClient.get()
                .uri("/api/posts")
                .exchange()
                .expectStatus().isOk()
                .expectBody(Post[].class)
                .value(posts -> assertThat(posts.length).isGreaterThan(4));
    }

    @Test
    void shouldCreateNewPostWhenPostIsValid() {
        Post post = new Post(101L, 1L, "101 Title", null);

        restTestClient.post()
                .uri("/api/posts")
                .body(post)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(Post.class)
                .value(created -> {
                    assertThat(created).isNotNull();
                    assertThat(created.id()).isEqualTo(101);
                    assertThat(created.userId()).isEqualTo(1);
                    assertThat(created.title()).isEqualTo("101 Title");
                });
    }
}
