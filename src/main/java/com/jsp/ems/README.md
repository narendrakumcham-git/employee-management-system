Overview
A scalable backend REST API for managing employee records and authentication workflows, 
designed using layered Spring Boot architecture and clean separation of concerns.
Key Features & Architecture
• RESTful API & Full CRUD: Supports employee registration (sign-up),
  authentication (sign-in), updating employee profiles, deleting records, 
  fetching individual employees by ID, and retrieving all employee listings.
• Layered Architecture & DTO Pattern: Decouples internal database entities from API 
  payloads using Request and Response Data Transfer Objects (DTOs) across Controller,
  Service, and Repository layers.
• Data Persistence: Built with Spring Data JPA and PostgreSQL for reliable relational data 
  storage and query execution.
• Input Validation: Enforces strict request payload constraints using Jakarta Bean Validation 
  annotations to ensure data integrity before processing.
• Global Exception Handling: Uses @RestControllerAdvice to intercept validation errors, 
  missing resources, and runtime exceptions, returning standardized HTTP status codes and 
  error responses.
• Aspect-Oriented Programming (AOP): Implements cross-cutting 
  concerns (such as execution tracking and request/service logging) 
  cleanly without cluttering core business logic.
 
 Tech Stack
• Language: Java 21
• Framework: Spring Boot (Spring Web, Spring Data JPA, Spring Validation, Spring AOP)
• Database: PostgreSQL
• Build Tool: Maven
