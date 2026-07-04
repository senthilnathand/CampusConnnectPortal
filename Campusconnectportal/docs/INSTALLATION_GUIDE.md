# Installation Guide

## Prerequisites
- Java 21
- Docker Desktop
- Maven 3.9+

## Steps
1. Start PostgreSQL and Redis with Docker Compose.
2. Set environment variables for the database and JWT secret if needed.
3. Run `mvn spring-boot:run`.
4. Open Swagger at http://localhost:8080/swagger-ui.html.
