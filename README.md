
# Authentication Backend API
A RESTful authentication backend built with Java 21, Spring Boot and MySQL.

## Features
- User registration (Sign Up)
- User login
- BCrypt password encryption
- JWT-based authentication
- Forgot password
- Password reset with token expiration
- Protected API endpoints

## Technologies
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- MySQL
- JWT (JJWT)
- Maven
- Postman

## Project Setup
1. Clone the repository.
2. Create a MySQL database named `auth_backend`.
3. Configure the required environment variables:

    - DB_URL
    - DB_USERNAME
    - DB_PASSWORD
    - JWT_SECRET
    - JWT_EXPIRATION

4. Run the application:

   `mvnw.cmd spring-boot:run`

## API Endpoints
| Method | Endpoint | Description |
|---|---|---|
| POST | /api/auth/signup | Register user |
| POST | /api/auth/login | Login |
| POST | /api/auth/forgot-password | Generate reset token |
| POST | /api/auth/reset-password | Reset password |
| GET | /api/test/secure | Test protected access |

## Authentication
Protected endpoints require a valid JWT:

`Authorization: Bearer <your-token>`

## Database
MySQL is used for persistent user and password-reset-token storage.

## License
MIT License
