# Student Management System

A Spring Boot REST API for managing users, students, courses, and enrollments with role-based security.

---

## 🚀 Tech Stack

- Java 25
- Spring Boot 4
- Spring Security (Basic Auth)
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok

---

## 📌 Features

- User Registration (DTO based)
- Role-based Authorization (ADMIN / USER)
- Global Exception Handling
- Proper HTTP Status Codes
- Validation using @Valid
- CRUD Operations
- Layered Architecture (Controller → Service → Repository)

---

## 🔐 Security

- Basic Authentication
- Password encrypted using BCrypt
- ADMIN can delete users
- USER has limited access

---

## 📂 Project Structure

controller/
service/
repository/
entity/
dto/
exception/
config/


---

## ⚙️ API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST   | /users | Create User |
| GET    | /users | Get All Users |
| PUT    | /users/{id} | Update User |
| DELETE | /users/{id} | Delete User (ADMIN only) |

---

## 🛠 How To Run

1. Clone the repository
2. Configure MySQL in `application.properties`
3. Run the application
4. Access APIs via Postman or Swagger

---

## 👨‍💻 Author

Ashish Kumar Shatapathy
