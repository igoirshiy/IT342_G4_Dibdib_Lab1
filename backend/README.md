# Student Grade Tracker - Backend API

This is the Spring Boot backend for the Student Grade Tracker application.

## Setup Instructions

1. **Install MySQL** (if not already installed)
2. **Create Database**:
   ```sql
   CREATE DATABASE student_grade_tracker;
   ```

3. **Update Configuration**:
   - Edit `src/main/resources/application.properties`
   - Update your MySQL username and password
   - Update the JWT secret key

4. **Build and Run**:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

## API Endpoints

### Authentication

#### Register a new user
- **POST** `/api/auth/register`
- **Request Body**:
```json
{
  "email": "user@example.com",
  "password": "password123",
  "firstName": "John",
  "lastName": "Doe"
}
```

#### Login
- **POST** `/api/auth/login`
- **Request Body**:
```json
{
  "email": "user@example.com",
  "password": "password123"
}
```
- **Response**:
```json
{
  "token": "jwt_token_here",
  "type": "Bearer",
  "id": 1,
  "email": "user@example.com",
  "firstName": "John",
  "lastName": "Doe"
}
```

### User Management

#### Get current user (protected)
- **GET** `/api/user/me`
- **Headers**: `Authorization: Bearer YOUR_JWT_TOKEN`
- **Response**:
```json
{
  "id": 1,
  "email": "user@example.com",
  "firstName": "John",
  "lastName": "Doe",
  "fullName": "John Doe"
}
```

### Test Endpoints

#### Public endpoint (no authentication required)
- **GET** `/api/test/public`

#### Protected endpoint (authentication required)
- **GET** `/api/test/user`
- **Headers**: `Authorization: Bearer YOUR_JWT_TOKEN`

## Security Features

- **JWT Authentication**: All protected endpoints require a valid JWT token
- **BCrypt Password Encryption**: All passwords are securely hashed
- **CORS Enabled**: Configured to work with frontend applications
- **Input Validation**: All inputs are validated using Jakarta Validation

## Database Schema

The application automatically creates the following table:

### users
- `id` (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
- `email` (VARCHAR(50), UNIQUE)
- `password` (VARCHAR(100))
- `first_name` (VARCHAR(50))
- `last_name` (VARCHAR(50))

## Technologies Used

- **Spring Boot 3.2.0**
- **Spring Security**
- **Spring Data JPA**
- **MySQL**
- **JWT (JSON Web Tokens)**
- **BCrypt**
- **Maven**