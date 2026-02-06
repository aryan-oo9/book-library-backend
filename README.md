# Book Library Backend API

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.2-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue.svg)](https://www.postgresql.org/)
[![License](https://img.shields.io/badge/License-Educational-yellow.svg)]()

A secure RESTful API for managing personal book collections with JWT-based authentication.

**Live Repository:** [https://github.com/aryan-oo9/book-library-backend](https://github.com/YOUR_USERNAME/book-library-backend)

## 📋 Table of Contents

- [Overview](#overview)
- [Technology Stack](#technology-stack)
- [Features](#features)
- [Project Structure](#project-structure)
- [Setup Instructions](#setup-instructions)
- [API Endpoints](#api-endpoints)
- [Authentication Flow](#authentication-flow)
- [Database Schema](#database-schema)
- [Testing](#testing)

---

## 🎯 Overview

This is a secure Book Library management system where users can:
- Register and login with JWT authentication
- Manage their personal book collection
- Perform CRUD operations on books
- Each user can only access their own books (data isolation)

---

## 🛠️ Technology Stack

### Backend Framework
- **Java 21**
- **Spring Boot 4.0.2**
- **Spring Security** (JWT-based authentication)
- **Spring Data JPA** (Database ORM)

### Database
- **PostgreSQL** (Production-ready relational database)

### Security
- **JWT (JSON Web Tokens)** for stateless authentication
- **BCrypt** for password hashing

### Build Tool
- **Maven**

### Libraries
- **Lombok** - Reduces boilerplate code
- **JJWT** - JWT token generation and validation
- **Jakarta Validation** - Input validation

---

## ✨ Features

### Security Features
- ✅ JWT-based authentication (stateless)
- ✅ Password encryption using BCrypt
- ✅ Token expiration (24 hours)
- ✅ Protected API endpoints
- ✅ User-specific data access

### API Features
- ✅ User registration and login
- ✅ Complete CRUD operations for books
- ✅ Input validation
- ✅ Global exception handling
- ✅ RESTful API design

### Code Quality
- ✅ Layered architecture (Controller → Service → Repository)
- ✅ DTO pattern (no entity exposure)
- ✅ Custom exceptions
- ✅ Clean code structure

---

## 📁 Project Structure
```
book-library-backend/
├── src/main/java/com/library/booklibrary/
│   ├── config/
│   │   └── SecurityConfig.java          # Security configuration
│   ├── controller/
│   │   ├── AuthController.java          # Authentication endpoints
│   │   └── BookController.java          # Book CRUD endpoints
│   ├── dto/
│   │   ├── AuthResponse.java            # Login/Register response
│   │   ├── BookRequest.java             # Book create/update request
│   │   ├── BookResponse.java            # Book response
│   │   ├── LoginRequest.java            # Login request
│   │   └── RegisterRequest.java         # Registration request
│   ├── entity/
│   │   ├── Book.java                    # Book entity
│   │   └── User.java                    # User entity
│   ├── exception/
│   │   ├── DuplicateResourceException.java
│   │   ├── GlobalExceptionHandler.java   # Global error handling
│   │   └── ResourceNotFoundException.java
│   ├── repository/
│   │   ├── BookRepository.java          # Book database access
│   │   └── UserRepository.java          # User database access
│   ├── security/
│   │   ├── JwtAuthenticationFilter.java # JWT validation filter
│   │   ├── JwtUtil.java                 # JWT generation/validation
│   │   └── UserDetailsServiceImpl.java  # User authentication
│   ├── service/
│   │   ├── AuthService.java             # Authentication logic
│   │   └── BookService.java             # Book business logic
│   └── BookLibraryBackendApplication.java
├── src/main/resources/
│   └── application.properties           # Configuration
├── pom.xml                              # Maven dependencies
└── README.md
```

---

## 🚀 Setup Instructions

### Prerequisites

Make sure you have installed:
- Java JDK 17 or 21
- PostgreSQL (version 14+)
- Maven 3.6+ (or use Maven wrapper included)
- IntelliJ IDEA or any Java IDE

### Step 1: Clone the Repository
```bash
git clone <your-repository-url>
cd book-library-backend
```

### Step 2: Setup PostgreSQL Database

1. Open pgAdmin or PostgreSQL terminal
2. Create a new database:
```sql
CREATE DATABASE book_library;
```

### Step 3: Configure Application Properties

Edit `src/main/resources/application.properties`:
```properties
# Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/book_library
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD_HERE

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Server Configuration
server.port=8080

# JWT Configuration
jwt.secret=mySecretKeyForJWTTokenGenerationMustBeLongEnough12345
jwt.expiration=86400000
```

**Important:** Replace `YOUR_PASSWORD_HERE` with your PostgreSQL password.

### Step 4: Build the Project

Using Maven wrapper (recommended):
```bash
./mvnw clean install
```

Or using Maven:
```bash
mvn clean install
```

### Step 5: Run the Application

Using Maven wrapper:
```bash
./mvnw spring-boot:run
```

Or using Maven:
```bash
mvn spring-boot:run
```

Or run from IDE:
- Open `BookLibraryBackendApplication.java`
- Click the green play button ▶️

The application will start on `http://localhost:8080`

### Step 6: Verify Installation

Check console output for:
```
Started BookLibraryBackendApplication in X.XXX seconds
```

The database tables (`users` and `books`) will be created automatically.

---

## 📡 API Endpoints

### Base URL
```
http://localhost:8080
```

### Authentication Endpoints (Public)

#### 1. Register New User
```http
POST /api/auth/register
Content-Type: application/json

{
    "username": "johndoe",
    "email": "john@example.com",
    "password": "password123"
}
```

**Response (201 Created):**
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "type": "Bearer",
    "id": 1,
    "username": "johndoe",
    "email": "john@example.com"
}
```

#### 2. Login
```http
POST /api/auth/login
Content-Type: application/json

{
    "username": "johndoe",
    "password": "password123"
}
```

**Response (200 OK):**
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "type": "Bearer",
    "id": 1,
    "username": "johndoe",
    "email": "john@example.com"
}
```

---

### Book Endpoints (Protected - Requires JWT Token)

**Authentication Header Required:**
```
Authorization: Bearer <your-jwt-token>
```

#### 3. Get All Books
```http
GET /api/books
Authorization: Bearer <token>
```

**Response (200 OK):**
```json
[
    {
        "id": 1,
        "title": "The Great Gatsby",
        "author": "F. Scott Fitzgerald",
        "genre": "Fiction",
        "description": "A classic American novel",
        "readingStatus": "reading",
        "createdAt": "2026-02-05T10:30:00",
        "updatedAt": "2026-02-05T10:30:00"
    }
]
```

#### 4. Get Book by ID
```http
GET /api/books/{id}
Authorization: Bearer <token>
```

**Response (200 OK):**
```json
{
    "id": 1,
    "title": "The Great Gatsby",
    "author": "F. Scott Fitzgerald",
    "genre": "Fiction",
    "description": "A classic American novel",
    "readingStatus": "reading",
    "createdAt": "2026-02-05T10:30:00",
    "updatedAt": "2026-02-05T10:30:00"
}
```

#### 5. Create New Book
```http
POST /api/books
Authorization: Bearer <token>
Content-Type: application/json

{
    "title": "1984",
    "author": "George Orwell",
    "genre": "Dystopian Fiction",
    "description": "A dystopian social science fiction novel",
    "readingStatus": "to-read"
}
```

**Response (201 Created):**
```json
{
    "id": 2,
    "title": "1984",
    "author": "George Orwell",
    "genre": "Dystopian Fiction",
    "description": "A dystopian social science fiction novel",
    "readingStatus": "to-read",
    "createdAt": "2026-02-05T11:00:00",
    "updatedAt": "2026-02-05T11:00:00"
}
```

#### 6. Update Book
```http
PUT /api/books/{id}
Authorization: Bearer <token>
Content-Type: application/json

{
    "title": "1984",
    "author": "George Orwell",
    "genre": "Dystopian Fiction",
    "description": "A masterpiece of dystopian literature",
    "readingStatus": "completed"
}
```

**Response (200 OK):**
```json
{
    "id": 2,
    "title": "1984",
    "author": "George Orwell",
    "genre": "Dystopian Fiction",
    "description": "A masterpiece of dystopian literature",
    "readingStatus": "completed",
    "createdAt": "2026-02-05T11:00:00",
    "updatedAt": "2026-02-05T12:30:00"
}
```

#### 7. Delete Book
```http
DELETE /api/books/{id}
Authorization: Bearer <token>
```

**Response (204 No Content):**
```
(Empty response body)
```

---

## 🔐 Authentication Flow

### Registration Flow

1. User sends registration request with username, email, password
2. Backend validates input (username length, email format, password strength)
3. Backend checks for duplicate username/email
4. Password is hashed using BCrypt
5. User is saved to database
6. JWT token is generated and returned

### Login Flow

1. User sends login request with username and password
2. Backend verifies credentials against database
3. If valid, JWT token is generated
4. Token contains username and expiration time (24 hours)
5. Token is returned to client

### Protected Endpoint Flow

1. Client sends request with JWT token in Authorization header
2. `JwtAuthenticationFilter` intercepts the request
3. Token is extracted and validated
4. If valid, user is authenticated
5. Request proceeds to controller
6. User can only access their own data

---

## 🗄️ Database Schema

### Users Table

| Column     | Type         | Constraints           |
|------------|--------------|-----------------------|
| id         | BIGSERIAL    | PRIMARY KEY           |
| username   | VARCHAR(50)  | UNIQUE, NOT NULL      |
| email      | VARCHAR(100) | UNIQUE, NOT NULL      |
| password   | VARCHAR(255) | NOT NULL (BCrypt hash)|
| created_at | TIMESTAMP    |                       |

### Books Table

| Column         | Type          | Constraints                    |
|----------------|---------------|--------------------------------|
| id             | BIGSERIAL     | PRIMARY KEY                    |
| title          | VARCHAR(200)  | NOT NULL                       |
| author         | VARCHAR(100)  | NOT NULL                       |
| genre          | VARCHAR(50)   |                                |
| description    | VARCHAR(1000) |                                |
| reading_status | VARCHAR(20)   | 'reading', 'completed', 'to-read' |
| created_at     | TIMESTAMP     |                                |
| updated_at     | TIMESTAMP     |                                |
| user_id        | BIGINT        | FOREIGN KEY → users(id)        |

**Relationship:** One User has Many Books (One-to-Many)

---

## 🧪 Testing

### Using Postman

1. Import the API endpoints into Postman
2. Test registration and login to get JWT token
3. Use the token in Authorization header for all book endpoints
4. Test all CRUD operations

### Manual Testing Steps

1. **Register a user:**
    - POST to `/api/auth/register`
    - Save the returned token

2. **Create a book:**
    - POST to `/api/books` with Authorization header
    - Include token: `Bearer <your-token>`

3. **Get all books:**
    - GET to `/api/books` with Authorization header

4. **Update a book:**
    - PUT to `/api/books/1` with Authorization header

5. **Delete a book:**
    - DELETE to `/api/books/1` with Authorization header

6. **Test security:**
    - Try accessing `/api/books` without token
    - Should get 403 Forbidden

---

## 🎯 Validation Rules

### Registration
- Username: 3-50 characters, required
- Email: Valid email format, required
- Password: Minimum 6 characters, required

### Book Creation/Update
- Title: Required, max 200 characters
- Author: Required, max 100 characters
- Genre: Optional, max 50 characters
- Description: Optional, max 1000 characters
- Reading Status: 'reading', 'completed', or 'to-read'

---

## ⚠️ Error Responses

### 400 Bad Request (Validation Error)
```json
{
    "username": "Username must be between 3 and 50 characters",
    "email": "Email should be valid"
}
```

### 401 Unauthorized (Invalid Credentials)
```json
{
    "error": "Invalid username or password"
}
```

### 403 Forbidden (No/Invalid Token)
```json
{
    "error": "Access Denied"
}
```

### 404 Not Found (Resource Not Found)
```json
{
    "error": "Book not found or you don't have access"
}
```

### 409 Conflict (Duplicate Resource)
```json
{
    "error": "Username already exists"
}
```

---

## 🔧 Configuration

### JWT Settings
```properties
# JWT secret key (change in production!)
jwt.secret=mySecretKeyForJWTTokenGenerationMustBeLongEnough12345

# Token expiration (24 hours in milliseconds)
jwt.expiration=86400000
```

### Database Settings
```properties
# PostgreSQL connection
spring.datasource.url=jdbc:postgresql://localhost:5432/book_library
spring.datasource.username=postgres
spring.datasource.password=yourpassword

# Hibernate settings
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## 📝 Notes

- Passwords are never stored in plain text (BCrypt hashing)
- JWT tokens expire after 24 hours
- Users can only access their own books
- Database tables are auto-created on first run
- SQL queries are logged in console (for development)

---

## 👨‍💻 Developer

**Aryan Verma**  
Email: int.aryanverma@gmail.com  
GitHub: https://github.com/aryan-oo9

---

## 📄 License

This project is created for internship assessment purposes.

---

## 🙏 Acknowledgments

- Spring Boot Documentation
- JWT.io
- PostgreSQL Documentation