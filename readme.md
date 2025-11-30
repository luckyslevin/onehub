  # OneHub Employee Management API

  A Spring Boot REST API for managing employee data with validation, error handling, and persistence using H2 database.

  ## Overview

  OneHub is a simple employee management system that provides CRUD operations for employee records. The application follows modern Spring Boot practices with clean architecture, proper validation, and comprehensive error handling.

  ## Architecture & Design Decisions

  ### 1. **Layered Architecture**
  - **Controller Layer**: [`EmployeeController`](src/main/java/com/example/onehub/controller/EmployeeController.java) handles HTTP requests
  - **Service Layer**: [`EmployeeService`](src/main/java/com/example/onehub/service/EmployeeService.java) contains business logic
  - **Repository Layer**: [`EmployeeRepository`](src/main/java/com/example/onehub/repository/EmployeeRepository.java) handles data persistence
  - **Entity Layer**: [`Employee`](src/main/java/com/example/onehub/entity/Employee.java) represents the data model

  ### 2. **DTO Pattern Implementation**
  - **Request DTO**: [`CreateEmployeeRequest`](src/main/java/com/example/onehub/dto/CreateEmployeeRequest.java) for input validation
  - **Response DTO**: [`EmployeeResponse`](src/main/java/com/example/onehub/dto/EmployeeResponse.java) for controlled data exposure
  - **Mapping**: [`EmployeeMapper`](src/main/java/com/example/onehub/mapper/EmployeeMapper.java) using MapStruct for type-safe conversions

  ### 3. **Error Handling Strategy**
  - **Global Exception Handler**: [`GlobalExceptionHandler`](src/main/java/com/example/onehub/exception/GlobalExceptionHandler.java) provides centralized error management
  - **Structured Error Response**: [`ErrorResponse`](src/main/java/com/example/onehub/exception/ErrorResponse.java) ensures consistent error format
  - **Business Logic Validation**: Email uniqueness validation in [`EmployeeService`](src/main/java/com/example/onehub/service/EmployeeService.java)

  ### 4. **Technology Stack Choices**

  #### Core Framework
  - **Spring Boot 4.0.0**: Latest version for modern features and performance
  - **Java 25**: Cutting-edge Java version for latest language features

  #### Data & Persistence
  - **H2 Database**: In-memory database for development and testing
  - **Spring Data JPA**: Simplified data access layer
  - **PostgreSQL Dialect**: Ensures SQL compatibility for future migration

  #### Development Productivity
  - **Lombok**: Reduces boilerplate code with annotations
  - **MapStruct**: Compile-time bean mapping for performance and type safety
  - **Bean Validation**: Declarative input validation

  ## Key Features

  ### 1. **Employee Creation**
  - POST `/employees` endpoint
  - Comprehensive validation (email format, required fields)
  - Duplicate email prevention
  - Automatic ID generation

  ### 2. **Data Validation**
  - Field-level validation using Jakarta Bean Validation
  - Custom error messages for validation failures
  - Email uniqueness constraint at database level

  ### 3. **Error Handling**
  - Global exception handling for consistent responses
  - Detailed validation error messages
  - Proper HTTP status codes

  ## Database Configuration

  The application uses H2 database configured in [application.yml](src/main/resources/application.yml):

  ```yaml
  spring:
    datasource:
      url: jdbc:h2:file:./data/hrdb;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE;DEFAULT_NULL_ORDERING=HIGH
      driver-class-name: org.h2.Driver
    
    h2:
      console:
        enabled: true
        path: /h2-console
  ```

  - **File-based persistence**: Data survives application restarts
  - **PostgreSQL compatibility**: Eases future migration
  - **H2 Console**: Available at `/h2-console` for database inspection

  ## API Documentation

  ### Create Employee
  ```http
  POST /employees
  Content-Type: application/json

  {
      "title": "Mr",
      "firstname": "John",
      "surname": "Doe",
      "dob": "1990-01-01",
      "gender": "Male",
      "email": "john.doe@example.com",
      "address": "123 Main Street, City"
  }
  ```

  **Response (200 Ok):**
  ```json
  {
      "employeeNo": 1,
      "title": "Mr",
      "firstname": "John",
      "surname": "Doe",
      "email": "john.doe@example.com"
  }
  ```

  ## Building and Running

  ### Prerequisites
  - Java 25
  - Gradle 9.2.1

  ### Build the Application
  ```bash
  ./gradlew build
  ```

  ### Run the Application
  ```bash
  ./gradlew bootRun
  ```

  The application will start on `http://localhost:8080`