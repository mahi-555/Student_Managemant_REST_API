
# Student Management REST API Using Spring Boot

## 📌 Project Overview

The **Student Management REST API** is a simple RESTful web application developed using Java and Spring Boot. This application allows users to manage student information through basic CRUD (Create, Read, Update, Delete) operations.

The API handles HTTP requests and returns student information in JSON format. An ArrayList is used for temporary data storage, so no external database is required.

## 🎯 Objectives

- To understand RESTful web services.
- To develop REST API endpoints using Spring Boot.
- To implement CRUD operations.
- To handle HTTP requests and JSON responses.
- To test REST APIs using Postman.

## 🛠️ Technologies Used

- Java 17
- Spring Boot 3.5.7
- Spring Web
- Spring Validation
- Maven
- Postman
- IntelliJ IDEA

## 📂 Project Structure

```text
StudentManagementRESTAPI/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/studentmanagement/
│   │   │       ├── StudentManagementApplication.java
│   │   │       ├── controller/
│   │   │       │   └── StudentController.java
│   │   │       ├── model/
│   │   │       │   └── Student.java
│   │   │       └── service/
│   │   │           └── StudentService.java
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── postman/
│   └── Student-Management-REST-API.postman_collection.json
│
├── pom.xml
├── README.md
└── ASSIGNMENT-REPORT-TEMPLATE.md
```

## 👨‍🎓 Student Information

Each student contains the following information:

| Field | Description |
|---|---|
| ID | Unique Student ID |
| Name | Student Name |
| Email | Student Email Address |
| Department | Department Name |
| Semester | Current Semester |

## 🔗 REST API Endpoints

Base URL: `http://localhost:8080`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Add a new student |
| GET | `/api/students` | Retrieve all students |
| GET | `/api/students/{id}` | Retrieve student by ID |
| PUT | `/api/students/{id}` | Update student information |
| DELETE | `/api/students/{id}` | Delete a student |

## 📝 Sample JSON Request

To add a new student, send the following JSON data using a POST request:

```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "CSE",
  "semester": "5th"
}
```

## ⚙️ How to Run the Project

**Step 1: Clone the Repository**

```bash
git clone https://github.com/mahi-555/Student_Managemant_REST_API.git
```

**Step 2: Open the Project**

Open the project in IntelliJ IDEA.

**Step 3: Configure Java**

Make sure JDK 17 or later is installed.

**Step 4: Run the Application**

Run `StudentManagementApplication.java`.

Alternatively, use Maven:

```bash
mvn spring-boot:run
```

**Step 5: Test the API**

Open Postman and use:

```text
http://localhost:8080/api/students
```

Test all five REST API operations.

## 🧪 API Testing

The application can be tested using Postman.

The following operations are included:

1. POST – Add Student
2. GET – View All Students
3. GET – View Student by ID
4. PUT – Update Student
5. DELETE – Delete Student

A Postman collection is included in the `postman` folder.

## 📊 HTTP Status Codes

| Status Code | Meaning |
|---|---|
| 200 OK | Request successful |
| 201 Created | Student added successfully |
| 400 Bad Request | Invalid student information |
| 404 Not Found | Student does not exist |
| 409 Conflict | Duplicate student ID |

## 💾 Data Storage

This project uses Java ArrayList to store student information temporarily. The data is stored in memory and will be cleared when the application restarts.

No external database is required.

## 🎓 Learning Outcomes

Through this project, I learned how to:

- Create a Spring Boot application.
- Develop REST controllers.
- Handle HTTP methods.
- Implement CRUD operations.
- Exchange JSON data through REST APIs.
- Test APIs using Postman.

## 👩‍💻 Author

**Monira Akter Mahin**

ICT Undergraduate  
Mawlana Bhashani Science and Technology University (MBSTU)

GitHub: https://github.com/mahi-555/Student_Managemant_REST_API/tree/main

---

**Project:** Student Management REST API Using Spring Boot  
**Language:** Java  
**Framework:** Spring Boot  
**Build Tool:** Maven
