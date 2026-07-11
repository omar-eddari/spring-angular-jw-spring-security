# Banking Management Application

A production-oriented banking management application built with Spring Boot 3, Spring Data JPA, Hibernate, Validation, Lombok, MapStruct, H2, and OpenAPI.

## Architecture

The application follows a layered architecture:

- Controller -> Service -> Repository -> Database
- DTOs are used to expose clean API contracts
- Business rules are enforced in the service layer
- JPA entities are not exposed directly to the API

## Features

- Customer CRUD
- Current account creation
- Salary account creation
- Credit/debit operations
- Transfer between accounts
- Operation history
- Global exception handling
- OpenAPI documentation

## Run locally

```bash
./mvnw spring-boot:run
```

The application will be available at:

- API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console

## Sample requests

### Create a customer

```bash
curl -X POST http://localhost:8080/customers \
  -H 'Content-Type: application/json' \
  -d '{"name":"Alice","email":"alice@example.com"}'
```

### Create a current account

```bash
curl -X POST http://localhost:8080/accounts/current \
  -H 'Content-Type: application/json' \
  -d '{"customerId":1,"initialBalance":1000,"overdraft":200}'
```

### Credit an account

```bash
curl -X POST http://localhost:8080/accounts/credit \
  -H 'Content-Type: application/json' \
  -d '{"accountId":1,"amount":500,"type":"CREDIT","description":"Salary"}'
```

## Testing

```bash
./mvnw test
```
