<<<<<<< HEAD
# Employee Management System

## Project Overview
This project is a production-style Employee Management System built with Spring Boot, MongoDB, Thymeleaf, Bootstrap, and REST APIs. It is designed for interview preparation and demonstrates core full-stack capabilities such as CRUD operations, validation, exception handling, reporting, pagination, and MongoDB administration.

## Tech Stack
- Java 17+
- Spring Boot 3.x
- Spring Data MongoDB
- Maven
- Thymeleaf + Bootstrap 5 + JavaScript
- MongoDB + Compass

## Features
- Admin login
- Dashboard with summary cards
- Employee CRUD operations
- Department CRUD operations
- Search employees
- Reports and aggregation-based insights
- MongoDB administration demo page

## Installation Steps
1. Install Java 17 or newer.
2. Install MongoDB Community Edition.
3. Start MongoDB locally using `mongod`.
4. Run `mvn spring-boot:run` from the project root.
5. Open `http://localhost:8080`.

## MongoDB Installation
- Download MongoDB Community Edition from the official website.
- Start the service locally.
- Verify using `mongosh`.

## Spring Boot Setup
- Use Maven to build and run the app.
- Configure `application.properties` for the MongoDB connection string.

## API Documentation
- `POST /api/admin/login`
- `GET /api/employees`
- `POST /api/employees`
- `PUT /api/employees/{id}`
- `DELETE /api/employees/{id}`
- `GET /api/departments`
- `POST /api/departments`
- `PUT /api/departments/{id}`
- `DELETE /api/departments/{id}`

## Folder Structure
- controller
- service
- serviceImpl
- repository
- model
- dto
- config
- exception
- utility
- resources/templates

## MongoDB Commands
```bash
# Create a database
use employee_management

# Create a collection
 db.createCollection("employees")

# Create index
 db.employees.createIndex({ email: 1 }, { unique: true })
 db.employees.createIndex({ department: 1 })
 db.employees.createIndex({ employeeId: 1 }, { unique: true })

# Backup
 mongodump --db employee_management --out ./backup

# Restore
 mongorestore --db employee_management ./backup/employee_management
```

## Interview Questions
- What is the difference between SQL and NoSQL?
- Why is MongoDB suitable for flexible schemas?
- How does Spring Data MongoDB simplify repository access?
- What are the advantages of aggregation pipelines?

## Project Explanation
This system demonstrates a full-stack Java application with REST APIs, MongoDB persistence, validation, pagination, responsive UI, and report generation.

## Future Enhancements
- JWT-based authentication
- Role-based access control
- Cloud deployment
- Docker and Kubernetes support
- Advanced analytics dashboards
=======
# employee_management_system
>>>>>>> b97404694428a726ddf48cb0d987536cd5922640
