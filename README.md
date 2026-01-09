# Task Management Backend API

This project is a RESTful Task Management API built as part of the Backend Developer assignment.

---

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA (Hibernate)
- PostgreSQL
- Flyway (Database Migrations)
- JWT Authentication

---

## Prerequisites
- Java 17+
- Maven
- PostgreSQL

---

## Database Setup
Create a PostgreSQL database:

## sql
CREATE DATABASE taskdb;


## Update database credentials in:
- src/main/resources/application.properties

---
 - spring.datasource.url=jdbc:postgresql://localhost:5432/taskdb
- spring.datasource.username=postgres
- spring.datasource.password=your_password


## Running the Application

From the project root directory, run:

- mvn clean spring-boot:run


- The application will start at: http://localhost:8080

## Authentication (JWT)

- This application uses JWT-based authentication.

```md 
Login (Generate Token)
POST /api/auth/login


Request Body:

{
"email": "test@gmail.com"
}


Response:

{
"token": "<JWT_TOKEN>"
}

Using the Token

For all secured APIs, include the token in the request header:

Authorization: Bearer <JWT_TOKEN>
```
### API Endpoints
```md
User APIs

POST /api/users – Create a user

GET /api/users – Get all users (pagination supported)

GET /api/users/{id} – Get user by ID

Task APIs

POST /api/tasks – Create a task

GET /api/tasks – Get all tasks (filters + pagination)

GET /api/tasks/{id} – Get task by ID

PUT /api/tasks/{id} – Update a task

PATCH /api/tasks/{id}/status – Update task status

DELETE /api/tasks/{id} – Delete a task