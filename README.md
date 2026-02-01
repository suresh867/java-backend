# 🎓 Student Management System (CRUD)

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5-brightgreen?logo=springboot)
![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue?logo=postgresql)
![Status](https://img.shields.io/badge/SpringBootProject-CRUD-success)

A **Student Management System** built with **Spring Boot** to practice **REST APIs, CRUD operations, DTOs, exception handling, and database integration**.  
This project is ideal for **beginners** who want to understand the **Spring Boot layered architecture** with a PostgreSQL backend.

---

## ✨ Features

- ➕ Add a new student  
- 📖 View all students  
- 🔍 Get student by ID  
- ✏️ Update student details  
- ❌ Delete a student  
- ⚠️ Custom exception handling with clear error responses  

---

## 📂 Project Structure

student-management/
│── src/main/java/com/project/student_management
│ ├── controller/ # REST Controllers
│ ├── service/ # Business Logic
│ ├── repository/ # JPA Repositories
│ ├── dto/ # Data Transfer Objects
│ ├── exception/ # Custom Exceptions
│ └── StudentManagementApplication.java
│
│── src/main/resources
│ ├── application.properties
│
└── pom.xml




---

## 🚀 Project Endpoints

### 🔑 REST API Endpoints

| Method   | Endpoint             | Description           |
|----------|----------------------|-----------------------|
| `POST`   | `/api/students`      | ➕ Add a new student   |
| `GET`    | `/api/students`      | 📖 Get all students   |
| `GET`    | `/api/students/{id}` | 🔍 Get student by ID  |
| `PUT`    | `/api/students/{id}` | ✏️ Update student     |
| `DELETE` | `/api/students/{id}` | ❌ Delete student     |

---

## 🖼️ Example DTO

```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {
    private Long id;
    private String name;
    private String email;
    private String course;
}


Error Handling

Example error response when a student is not found:

{
  "timestamp": "2025-09-16T12:00:00",
  "message": "Student not found with ID 10",
  "status": 404
}


Validation error (duplicate email):

{
  "timestamp": "2025-09-16T12:10:00",
  "message": "Email already exists",
  "status": 400
}

⚙️ How to Run Locally
1️⃣ Clone the repository
git clone https://github.com/your-username/student-management.git
cd student-management

2️⃣ Configure PostgreSQL in application.properties
spring.datasource.url=jdbc:postgresql://localhost:5432/studentdb
spring.datasource.username=postgres
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

3️⃣ Build & Run the Project
mvn clean install
mvn spring-boot:run

4️⃣ Test with Postman / Browser

Get All Students 👉 http://localhost:8080/api/students

Add Student (POST) 👉 http://localhost:8080/api/students

Example request (POST):

{
  "name": "John Doe",
  "email": "john@example.com",
  "course": "Computer Science"
}

🎯 Learning Goals

✅ Understand Spring Boot project structure

✅ Implement CRUD REST APIs

✅ Work with DTOs & Entities

✅ Handle exceptions gracefully

✅ Integrate with PostgreSQL database
