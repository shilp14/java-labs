# Posts API

A Spring Boot REST API for managing posts, built to explore PostgreSQL integration and integration testing using Testcontainers.

## Tech Stack

- Java
- Spring Boot
- Gradle
- Spring Data JDBC
- PostgreSQL
- Testcontainers
- Docker Compose
- JUnit 5

## Features

- REST APIs for managing posts
- PostgreSQL database integration
- Integration testing with Testcontainers
- Database testing using a real PostgreSQL container
- Docker Compose configuration for running PostgreSQL locally

## Run the Application

Start PostgreSQL using Docker Compose:

```bash
docker compose up -d
```

Run the Spring Boot application:

```bash
./gradlew bootRun
```

## Run Tests

```bash
./gradlew test
```

Testcontainers starts a PostgreSQL container for integration tests.

## Stop PostgreSQL

```bash
docker compose down
```

## Learning Goals

- Spring Boot REST API development
- Spring Data JDBC
- PostgreSQL integration
- Integration testing with Testcontainers
- Docker Compose for local development