# Demo MongoDB (Spring Boot)

A professional-style demo REST API showing how to use MongoDB with Spring Boot using clear layers:
- API (`controller` + request/response DTOs)
- Service (`business rules`)
- Repository (`MongoRepository`)
- Domain model (`@Document` + indexes + auditing)
- Global exception handling and validation

## Features

- CRUD API for books: `/api/v1/books`
- Search by title/author with pagination and sorting
- ISBN uniqueness enforced with MongoDB unique index
- Bean validation with structured API errors
- Seed data on startup for demo usage
- Unit tests for service and controller layers

## Tech Stack

- Java 17
- Spring Boot 3.4.5
- Spring Data MongoDB
- Spring Web
- Spring Validation
- Springdoc OpenAPI (Swagger UI)
- JUnit 5 + Mockito + MockMvc

## Configuration

By default, the app expects MongoDB at:

- `mongodb://localhost:27017/demo_mongodb`

Override with environment variable:

- `MONGODB_URI`

Key properties are in `src/main/resources/application.properties`.

## Run

```bash
./mvnw spring-boot:run
```

The app runs on port `8081`.

## API Documentation

- OpenAPI JSON: `http://localhost:8081/api-docs`
- Swagger UI: `http://localhost:8081/swagger-ui.html`

## Test

```bash
./mvnw test
```

## Example Requests

Create a book:

```bash
curl -X POST http://localhost:8081/api/v1/books \
  -H "Content-Type: application/json" \
  -d '{
    "isbn":"978-0321356680",
    "title":"Effective Java",
    "author":"Joshua Bloch",
    "publishedYear":2018,
    "tags":["java","best-practices"]
  }'
```

List books:

```bash
curl "http://localhost:8081/api/v1/books?page=0&size=10&sortBy=createdAt&direction=desc"
```

Search books:

```bash
curl "http://localhost:8081/api/v1/books?q=spring"
```

