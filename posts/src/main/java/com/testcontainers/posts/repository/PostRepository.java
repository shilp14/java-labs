package com.testcontainers.posts.repository;

import com.testcontainers.posts.model.Post;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


public interface PostRepository extends ListCrudRepository<Post, Long> {
    Optional<Post> findByTitle(String title);
}
