package com.testcontainers.posts.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;

public record Post(@Id Long id, Long userId, String title,@Version Long version) {
}
