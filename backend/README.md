# Chit Fund Management - Backend

Spring Boot REST API for Chit Fund Management System

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8.0+

### Setup

1. **Create Database**
   ```sql
   CREATE DATABASE chitfund_db;
   ```

2. **Configure Database** (application.yml)
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/chitfund_db
       username: root
       password: your_password
   ```

3. **Build & Run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

Server runs on: `http://localhost:8080/api`

## Project Structure

```
src/main/java/com/chitfund/
├── config/           # Configuration classes
├── controller/       # REST API endpoints
├── dto/             # Data Transfer Objects
├── entity/          # JPA entities
├── repository/      # Data access layer
├── security/        # JWT & security
├── service/         # Business logic
└── ChitFundManagementApplication.java
```

## API Documentation

Swagger UI: `http://localhost:8080/api/swagger-ui.html`

## Key Features

- ✅ User Management with JWT Authentication
- ✅ Role-Based Access Control (RBAC)
- ✅ Chit Fund CRUD Operations
- ✅ Participant Management
- ✅ Payment Tracking
- ✅ Input Validation
- ✅ Error Handling
- ✅ CORS Support

## Environment Configuration

Edit `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/chitfund_db
    username: root
    password: root
    driver-class-name: com.mysql.cj.jdbc.Driver
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: false

jwt:
  secret: your-secret-key-min-256-bits-long
  expiration: 86400000 # 24 hours
  refresh-expiration: 604800000 # 7 days

server:
  port: 8080
  servlet:
    context-path: /api
```

## Dependencies

### Core
- Spring Boot 3.2.0
- Spring Data JPA
- Spring Security
- MySQL Connector

### JWT
- jjwt-api, jjwt-impl, jjwt-jackson

### Documentation
- Springdoc OpenAPI

### Utilities
- Lombok
- Validation API

## API Endpoints Summary

### Auth
- POST `/auth/register` - Register user
- POST `/auth/login` - Login user

### Chit Funds
- POST `/chit-funds` - Create (Admin)
- GET `/chit-funds` - List all
- GET `/chit-funds/{id}` - Get by ID
- PUT `/chit-funds/{id}` - Update (Admin)
- DELETE `/chit-funds/{id}` - Delete (Admin)

### Participants
- POST `/chit-funds/{chitFundId}/participants` - Add (Admin)
- GET `/chit-funds/{chitFundId}/participants` - List
- DELETE `/chit-funds/{chitFundId}/participants/{participantId}` - Remove (Admin)

### Payments
- POST `/chit-funds/{chitFundId}/payments` - Record (Admin)
- GET `/chit-funds/{chitFundId}/payments` - List
- PUT `/chit-funds/{chitFundId}/payments/{paymentId}/status/{status}` - Update (Admin)

## Security

- JWT Token-based authentication
- BCrypt password hashing
- Role-based access control
- CSRF protection
- CORS configuration

## Testing

```bash
mvn test
```

## Build

```bash
mvn clean package
```

JAR file: `target/chitfund-management-1.0.0.jar`

## Run JAR

```bash
java -jar target/chitfund-management-1.0.0.jar
```

## Database Tables

- users
- chit_funds
- participants
- payments

Auto-created on startup (ddl-auto: update)

## Logging

Configured in application.yml:
```yaml
logging:
  level:
    root: INFO
    com.chitfund: DEBUG
```

## CORS Configuration

Default allowed origins:
- http://localhost:4200
- http://localhost:3000

Edit in `ChitFundManagementApplication.java`

## Notes

- All API endpoints (except auth) require JWT token
- Token format: `Authorization: Bearer {token}`
- Admin-only endpoints require ADMIN role
- Automatic timestamp tracking (createdAt, updatedAt)

## Troubleshooting

**Database Connection Error**
- Verify MySQL is running
- Check credentials in application.yml
- Ensure database exists

**JWT Token Invalid**
- Check token format (Bearer prefix)
- Verify token hasn't expired
- Check secret key configuration

**Permission Denied**
- Verify user role (ADMIN/PARTICIPANT)
- Check token contains correct role

## Contact

For issues, check the main README.md
