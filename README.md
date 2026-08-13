# 💰 Personal Finance Manager - Backend

A secure RESTful Personal Finance Manager backend built using **Spring Boot**. It allows users to manage their personal finances by tracking income, expenses, categories, reports, and profile information with JWT-based authentication.

---

## 🚀 Features

- 🔐 JWT Authentication & Authorization
- 👤 User Registration & Login
- 📂 Category Management (CRUD)
- 💸 Transaction Management (CRUD)
- 📊 Dashboard Summary
- 📅 Monthly Reports
- 👤 User Profile Management
- ✅ Input Validation
- ⚠️ Global Exception Handling
- 🛡️ Spring Security
- 🗄️ MySQL Database
- 📦 RESTful APIs

---

## 🛠️ Tech Stack

- Java 21
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA (Hibernate)
- MySQL
- Maven
- Lombok
- Jakarta Validation

---

## 📂 Project Structure

```
src
├── controller
├── service
├── repository
├── entity
├── dto
├── exception
├── config
├── security
└── util
```

---

## 📌 API Modules

### Authentication
- Register User
- Login User

### Categories
- Add Category
- Get Categories
- Update Category
- Delete Category

### Transactions
- Add Transaction
- Get Transactions
- Update Transaction
- Delete Transaction
- Search Transactions

### Dashboard
- Total Income
- Total Expense
- Balance
- Recent Transactions

### Reports
- Monthly Summary
- Income
- Expense
- Balance

### Profile
- Get Profile
- Update Profile

---

## 🔒 Security

- JWT Authentication
- Password Encryption using BCrypt
- Protected REST APIs
- User-specific data isolation
- Role-based authorization

---

## ⚙️ Installation

### Clone Repository

```bash
git clone https://github.com/adarsh8106/personal-finance-manager-backend.git
```

### Open Project

Import as a Maven project in IntelliJ IDEA.

### Configure Database

Update `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/personal_finance_manager
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### Run Application

```bash
mvn spring-boot:run
```

Server runs at

```
http://localhost:8090
```

---

## 🧪 Testing

The APIs were tested using:

- Postman

---

## 👨‍💻 Author

**Adarsh Sonawane**

GitHub:
https://github.com/adarsh8106
