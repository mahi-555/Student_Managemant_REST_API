# Student Management REST API

A simple RESTful backend application developed with Java 17, Spring Boot, Spring Web, Maven, and an in-memory `ArrayList`. It implements all five CRUD operations required by the assignment.

## Requirements

- JDK 17 or later
- IntelliJ IDEA (or another Java IDE)
- Maven (the project includes `pom.xml`)
- Postman

## Run in IntelliJ IDEA

1. Extract the ZIP file.
2. Open the `StudentManagementRESTAPI` folder in IntelliJ IDEA.
3. Wait for Maven dependencies to download.
4. Make sure Project SDK is set to JDK 17 or later.
5. Open `StudentManagementApplication.java`.
6. Click the green Run button beside the `main` method.
7. The server starts at `http://localhost:8080`.

You can also run from a terminal in the project folder:

```bash
mvn spring-boot:run
```

## Student fields

| Field | Type | Description |
|---|---|---|
| id | Long | Unique student ID |
| name | String | Student name |
| email | String | Student email |
| department | String | Department name |
| semester | String | Current semester |

## API endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Description | Success status |
|---|---|---|---|
| POST | `/api/students` | Add a student | 201 Created |
| GET | `/api/students` | Get all students | 200 OK |
| GET | `/api/students/{id}` | Get student by ID | 200 OK |
| PUT | `/api/students/{id}` | Update a student | 200 OK |
| DELETE | `/api/students/{id}` | Delete a student | 200 OK |

A missing student returns `404 Not Found`. Adding a duplicate ID returns `409 Conflict`. Invalid input returns `400 Bad Request`.

## Sample JSON

Use this JSON body for POST (`Body` -> `raw` -> `JSON`):

```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "CSE",
  "semester": "5th"
}
```

For PUT `/api/students/101`, send an updated JSON body. The ID in the URL is used as the student ID.

## Test using Postman

Import `postman/Student-Management-REST-API.postman_collection.json` into Postman. Start the Spring Boot application before sending requests. Run the requests in this order:

1. Add Student (POST)
2. Get All Students (GET)
3. Get Student by ID (GET)
4. Update Student (PUT)
5. Delete Student (DELETE)

Take your own screenshots of the Postman request and response for all five operations. Add these screenshots to your assignment report.

## Project structure

```text
StudentManagementRESTAPI
├── src
│   ├── main
│   │   ├── java/com/example/studentmanagement
│   │   │   ├── StudentManagementApplication.java
│   │   │   ├── controller/StudentController.java
│   │   │   ├── model/Student.java
│   │   │   └── service/StudentService.java
│   │   └── resources/application.properties
│   └── test/java/com/example/studentmanagement
├── postman
│   └── Student-Management-REST-API.postman_collection.json
├── pom.xml
└── README.md
```

## Storage note

This assignment uses an in-memory `ArrayList`, as allowed in the assignment instructions. Data is temporary and is cleared when the application is stopped or restarted. No external database is required.
