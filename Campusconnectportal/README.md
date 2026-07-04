# Campus Connect Pro

Campus Connect Pro is an enterprise-style backend for a university management platform built with Java 21, Spring Boot 3.x, Spring Security 6, PostgreSQL, Redis, JWT, Flyway, Docker and OpenAPI.

## Features
- Authentication and authorization with JWT, refresh tokens and role-based access
- User, department, student and faculty management
- Extensible modular architecture for attendance, examinations, placements, library, fees and notifications
- OpenAPI documentation, actuator health checks and central exception handling

## Getting Started
1. Ensure Docker Desktop and Java 21 are installed.
2. Start PostgreSQL and Redis with Docker Compose.
3. Run `mvn spring-boot:run`.

## API Docs
- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI: http://localhost:8080/v3/api-docs
