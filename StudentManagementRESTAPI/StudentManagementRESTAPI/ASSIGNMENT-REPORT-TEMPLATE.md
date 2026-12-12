# Assignment Report
## Student Management REST API Using Spring Boot

**Submitted by:** Monira Akter Mahin

**Student ID:** IT24017

**Department:** Information and Communication Technology

**Course Title:** Software Engineering and Project Management

**Submission Date:** 10 December 2026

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

<img width="897" height="806" alt="POST" src="https://github.com/user-attachments/assets/d8b7fb00-7c33-4aac-b187-bb680c8ac605" />

### 4.2 View All Students (GET)

<img width="953" height="795" alt="GET" src="https://github.com/user-attachments/assets/64b439a1-3506-4fc0-aadb-2d91f1f77aee" />

### 4.3 View Student by ID (GET)

<img width="906" height="755" alt="GET1" src="https://github.com/user-attachments/assets/60910392-c856-4065-a7d0-1b1bc88d69f6" />

### 4.4 Update Student (PUT)

<img width="907" height="753" alt="PUT" src="https://github.com/user-attachments/assets/2ffd78e1-e783-4149-addb-ebf1157d85e7" />

### 4.5 Delete Student (DELETE)

<img width="916" height="685" alt="png" src="https://github.com/user-attachments/assets/e868f0b7-0aab-4939-bf2d-e7483913b923" />


## 5. Conclusion

The Student Management REST API was developed successfully using Java and Spring Boot. The application demonstrates the basic concepts of RESTful web services, HTTP methods, request mapping, JSON data exchange, and CRUD operations. Postman can be used to test each endpoint. The project uses an ArrayList for temporary storage, which satisfies the assignment requirement without requiring a database.
