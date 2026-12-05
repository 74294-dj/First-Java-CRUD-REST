# First-Java-CRUD-REST

Spring Boot REST API for managing customers (Java 17, Spring Data JPA, H2).

## Run
    mvn spring-boot:run
    mvn test

Set `app.info.student-id` in `src/main/resources/application.properties`.

## Endpoints
| Method | URL | Result |
|---|---|---|
| GET | /api/customers | 200 list |
| GET | /api/customers?name=John | 200 filtered list |
| GET | /api/customers/{id} | 200 / 404 |
| POST | /api/customers | 201 / 400 |
| PUT | /api/customers/{id} | 200 / 400 / 404 |
| DELETE | /api/customers/{id} | 204 / 404 |
| GET | /api/info | 200 (no auth) |

## Example
    curl -i -X POST localhost:8080/api/customers -H "Content-Type: application/json" \
      -d '{"firstName":"Eve","lastName":"Adams","email":"eve@example.com"}'
## API Documentation

This project provides REST API endpoints for managing customers.

### Main Features
- Create a new customer.
- Retrieve all customers.
- Retrieve a customer by ID.
- Update customer information.
- Delete a customer.

### Technologies Used
- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database

### API Testing
The REST API can be tested using Postman or a similar API testing tool.
