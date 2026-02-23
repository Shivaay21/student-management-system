# 🎓 Student Management System

A production-ready Spring Boot REST API for managing students.  
This project demonstrates clean architecture, pagination, sorting, validation, global exception handling, Swagger documentation, and unit testing using industry best practices.

---

## 📌 Features

- Create Student
- Get All Students (Pagination & Sorting)
- Get Student By ID
- Update Student
- Delete Student
- Email Uniqueness Validation
- Global Exception Handling
- Swagger / OpenAPI Documentation
- Unit Testing with JUnit & Mockito

---

## 🛠 Tech Stack

- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- ModelMapper
- OpenAPI / Swagger
- Maven
- JUnit 5
- Mockito

---

## 🏗 Architecture

The project follows a layered architecture:


controller → service → repository → database


### Package Structure


com.example.studentmanagementsystem
├── config
├── controller
├── dto
├── entity
├── exception
├── repository
├── service


---

## 📂 API Endpoints

| Method | Endpoint | Description |
|--------|----------|------------|
| POST   | /api/students        | Create new student |
| GET    | /api/students        | Get all students (with pagination & sorting) |
| GET    | /api/students/{id}   | Get student by ID |
| PUT    | /api/students/{id}   | Update student |
| DELETE | /api/students/{id}   | Delete student |

---

## 🔎 Pagination Example


GET /api/students?page=0&size=5&sortBy=name&sortDir=asc


---

## 📘 Swagger API Documentation

After running the application, open:


http://localhost:8080/swagger-ui.html


---

## ⚙️ How To Run Locally

1. Clone the repository


git clone https://github.com/yourusername/student-management-system.git


2. Navigate to the project directory


cd student-management-system


3. Build the project


mvn clean install


4. Run the application


mvn spring-boot:run


---

## 🧪 Running Tests


mvn test


---

## ✅ Key Highlights

- Clean layered architecture
- DTO pattern implementation
- Validation using Jakarta Validation
- Custom exception handling
- Email uniqueness constraint
- Pagination & dynamic sorting
- Unit testing with Mockito
- Production-ready code structure

---

## 👨‍💻 Author

Shivaay

If you found this project helpful, feel free to ⭐ the repository.
