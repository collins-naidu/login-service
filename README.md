# Auth Service

This is a Spring Boot application that provides authentication and authorization services.

## Features

- Health check endpoint
- User signup, login, and forgot password
- JWT-based authentication
- Role-based authorization
- Global exception handling
- Logging

## Prerequisites

- Java 17
- Maven

## How to Build

To build the project, run the following command:

```bash
./mvnw clean package
```

## How to Run

To run the application, use the following command:

```bash
java -jar target/auth-service-0.0.1-SNAPSHOT.jar
```

The application will be available at `http://localhost:8080`.

## Endpoints

### Health Check

- **GET** `/health`
  - Returns `OK` if the application is running.

### Authentication

- **POST** `/api/auth/signup`
  - Creates a new user.
  - Request body:
    ```json
    {
      "username": "testuser",
      "password": "password",
      "email": "test@example.com"
    }
    ```

- **POST** `/api/auth/login`
  - Authenticates a user and returns a JWT token.
  - Request body:
    ```json
    {
      "username": "testuser",
      "password": "password"
    }
    ```
  - Response body:
    ```json
    {
      "token": "..."
    }
    ```

- **POST** `/api/auth/forgot-password`
  - Resets the password for a user.
  - Request body:
    ```json
    {
      "email": "test@example.com"
    }
    ```

### Protected Endpoints

All endpoints other than the ones listed above are protected and require a valid JWT token in the `Authorization` header.

Example:

```bash
curl -H "Authorization: Bearer <token>" http://localhost:8080/api/some-protected-endpoint
```
