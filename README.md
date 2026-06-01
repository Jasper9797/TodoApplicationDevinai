# Spring Boot Todo App

A simple Todo application built with Spring Boot, exposing CRUD REST APIs backed by an in-memory H2 database, documented with Swagger/OpenAPI, built with Maven, and covered by JUnit tests.

## Tech stack

- Java 17
- Spring Boot 3.3.x (Web, Data JPA, Validation)
- H2 in-memory database
- springdoc-openapi (Swagger UI)
- Maven (with Maven Wrapper)
- JUnit 5 + Spring Boot Test + MockMvc

## Running

```bash
./mvnw spring-boot:run
```

The app starts on http://localhost:8080.

## Building & testing

```bash
./mvnw clean verify
```

## API

Base path: `/api/todos`

| Method | Path             | Description        | Success status |
|--------|------------------|--------------------|----------------|
| GET    | `/api/todos`     | List all todos     | 200            |
| GET    | `/api/todos/{id}`| Get a todo by id   | 200 / 404      |
| POST   | `/api/todos`     | Create a todo      | 201            |
| PUT    | `/api/todos/{id}`| Update a todo      | 200 / 404      |
| DELETE | `/api/todos/{id}`| Delete a todo      | 204 / 404      |

### Example

```bash
# Create
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{"title":"Buy groceries","description":"Milk, eggs","completed":false}'

# List
curl http://localhost:8080/api/todos
```

## Swagger / OpenAPI

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

## H2 console

- http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:tododb`
- User: `sa` (no password)
