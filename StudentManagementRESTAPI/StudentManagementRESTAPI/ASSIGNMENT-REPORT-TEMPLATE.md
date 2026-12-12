# Assignment Report
## Student Management REST API Using Spring Boot

**Submitted by:** [Your Name]  
**Student ID:** [Your Student ID]  
**Department:** [Your Department]  
**Course Title:** [Course Title]  
**Submission Date:** 12 December 2026

## 1. Introduction

The objective of this assignment is to develop a simple RESTful web application using Java Spring Boot to manage student information. The application performs Create, Read, Update, and Delete (CRUD) operations through REST API endpoints. The project uses Spring Web to handle HTTP requests and an in-memory ArrayList to store student records. Postman is used to test the API endpoints.

## 2. Project Structure

The project is organized into the following main components:

- **StudentManagementApplication:** Main class that starts the Spring Boot application.
- **Student:** Model class containing student ID, name, email, department, and semester.
- **StudentController:** REST controller that maps HTTP requests to the required API operations.
- **StudentService:** Service class that performs student data operations using an ArrayList.
- **application.properties:** Application configuration, including the server port.
- **pom.xml:** Maven configuration and project dependencies.

## 3. API Endpoint Descriptions

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Adds a new student |
| GET | `/api/students` | Retrieves all students |
| GET | `/api/students/{id}` | Retrieves a student by ID |
| PUT | `/api/students/{id}` | Updates an existing student |
| DELETE | `/api/students/{id}` | Deletes a student by ID |

The application returns suitable HTTP status codes. For example, `201 Created` is returned when a student is added successfully, `200 OK` for successful retrieval/update/deletion, and `404 Not Found` when the requested student does not exist.

## 4. Postman Testing Screenshots

Insert your own screenshots below. Start the application and execute each request in Postman before capturing the screenshot.

### 4.1 Add Student (POST)

[Insert POST screenshot here]

### 4.2 View All Students (GET)

[Insert GET all screenshot here]

### 4.3 View Student by ID (GET)

[Insert GET by ID screenshot here]

### 4.4 Update Student (PUT)

[Insert PUT screenshot here]

### 4.5 Delete Student (DELETE)

[Insert DELETE screenshot here]

## 5. Conclusion

The Student Management REST API was developed successfully using Java and Spring Boot. The application demonstrates the basic concepts of RESTful web services, HTTP methods, request mapping, JSON data exchange, and CRUD operations. Postman can be used to test each endpoint. The project uses an ArrayList for temporary storage, which satisfies the assignment requirement without requiring a database.
