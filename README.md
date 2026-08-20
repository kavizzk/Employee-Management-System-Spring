# Employee Management System – Spring Boot

## 📌 Project Overview

The **Employee Management System** is a web-based application developed using **Spring Boot**, **Spring Data JPA**, **Thymeleaf**, and **MySQL**. The system helps organizations manage employee records, leave requests, and asset requests through an easy-to-use interface.

This project demonstrates CRUD operations, form validation, database integration, pagination, and MVC architecture using Spring Boot.

---

## 🚀 Features

### Employee Management

* Add new employees
* View employee list with pagination
* Update employee details
* Delete employees
* View employee profile

### Leave Management

* Apply for leave
* View leave history
* Manage leave requests
* Track leave status

### Asset Management

* Request company assets
* View asset request history
* Manage asset requests
* Delete asset requests

---

## 🛠 Technologies Used

| Technology      | Version          |
| --------------- | ---------------- |
| Java            | 21               |
| Spring Boot     | 4.1.0            |
| Spring MVC      | Included         |
| Spring Data JPA | Included         |
| Thymeleaf       | Included         |
| Hibernate       | ORM Framework    |
| MySQL           | Database         |
| Gradle          | Build Tool       |
| Bootstrap       | Frontend Styling |
| HTML5, CSS3     | UI Development   |

---

## 📂 Project Structure

```text
com.employee
│
├── controller
│   ├── HomeController
│   ├── EmployeeController
│   ├── LeaveController
│   ├── AssetController
│   └── AdminController
│
├── entity
│   ├── Employee
│   ├── LeaveRequest
│   └── AssetRequest
│
├── repository
│   ├── EmployeeRepository
│   ├── LeaveRepository
│   └── AssetRepository
│
├── service
│   ├── EmployeeService
│   ├── LeaveService
│   └── AssetService
│
└── EmployeeManagementApplication
```

---

## 🗄 Database Configuration

Create a MySQL database before running the application.

### Database Name

```sql
CREATE DATABASE employeedb;
```

### Application Properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employeedb
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

> Replace `YOUR_PASSWORD` with your MySQL password.

---

## ▶ How to Run the Project

### Prerequisites

* Java 21
* MySQL Server
* Gradle
* Eclipse / IntelliJ IDEA / VS Code

### Step 1: Clone Repository

```bash
git clone https://github.com/kavizzk/Employee-Management-System-Spring.git
```

### Step 2: Open Project

Open the project in:

* Eclipse
* IntelliJ IDEA
* VS Code

### Step 3: Create Database

```sql
CREATE DATABASE employeedb;
```

### Step 4: Configure MySQL

Update the database credentials inside:

```text
src/main/resources/application.properties
```

### Step 5: Run Application

Using Gradle:

```bash
./gradlew bootRun
```

Or run:

```java
EmployeeManagementApplication.java
```

as a Spring Boot Application.

---

## 🌐 Application Details

| Property         | Value              |
| ---------------- | ------------------ |
| Application Name | EmployeeManagement |
| Server Port      | 8086               |
| Database         | MySQL              |
| Database Name    | employeedb         |

### Access Application

```text
http://localhost:8086
```

---

## 📸 Main Modules

### Employee Module

* Add Employee
* Update Employee
* Delete Employee
* Employee Profile
* Employee Listing

### Leave Module

* Apply Leave
* Leave History
* Leave Requests

### Asset Module

* Asset Request
* Asset History
* Asset Management

---

## 🎯 Learning Outcomes

This project demonstrates:

* Spring Boot MVC Architecture
* Controller-Service-Repository Pattern
* Thymeleaf Template Engine
* Spring Data JPA
* Hibernate ORM
* CRUD Operations
* Pagination
* Form Validation
* MySQL Integration
* Exception Handling

---

## 👨‍💻 Author

**Kavitha Selvam**

GitHub Repository:

[Employee-Management-System-Spring](https://github.com/kavizzk/Employee-Management-System-Spring?utm_source=chatgpt.com)

---

## ⭐ Support

If you found this project useful, consider giving the repository a star on GitHub.

Happy Coding! 🚀
