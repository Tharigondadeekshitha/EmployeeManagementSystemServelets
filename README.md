# Employee Management System

## 📌 Project Overview

The **Employee Management System** is a web-based Java application developed using **Java Servlets, JDBC, MySQL, HTML, and Apache Tomcat**. It allows users to manage employee records by performing operations such as **adding**, **viewing**, and **deleting** employees.

This project was created to gain hands-on experience with Java web development, JDBC database connectivity, and the MVC architecture.

---

## 🚀 Features

- ➕ Add a new employee
- 👀 View employee records
- ❌ Delete employee records
- 🔗 JDBC connectivity with MySQL
- 🌐 HTML-based user interface
- ⚡ Deployable on Apache Tomcat

---

## 🛠️ Technologies Used

- Java
- Java Servlets
- JDBC
- MySQL
- HTML
- Apache Tomcat
- Eclipse IDE

---

## 📁 Project Structure

```text
EmployeeManagementServlet
│
├── src/main/java
│   ├── com.emp.model
│   │     Employee.java
│   │
│   ├── com.emp.dao
│   │     EmployeeDAO.java
│   │
│   ├── com.emp.servlet
│   │     AddEmployeeServlet.java
│   │     ViewEmployeeServlet.java
│   │     DeleteEmployeeServlet.java
│   │
│   └── com.emp.util
│         DBConnection.java
│
├── src/main/webapp
│   ├── index.html
│   ├── addemployee.html
│   └── WEB-INF
│         web.xml
```

---

## 🗄️ Database Setup

### Create Database

```sql
CREATE DATABASE EmployeeServelet;
USE EmployeeServelet;
```

### Create Table

```sql
CREATE TABLE Employee_Details (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    depart VARCHAR(100) NOT NULL,
    phone BIGINT NOT NULL
);
```

---

## ⚙️ Configure Database Connection

Update the database credentials in:

```text
src/main/java/com/emp/util/DBConnection.java
```

```java
private static final String URL = "jdbc:mysql://localhost:3306/EmployeeServelet";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

---

## ▶️ How to Run

1. Clone the repository.

```bash
git clone https://github.com/your-username/EmployeeManagementServlet.git
```

2. Import the project into Eclipse.

3. Add the MySQL JDBC Driver (`mysql-connector-j.jar`) to the project's build path.

4. Configure Apache Tomcat.

5. Create the database and table using the SQL commands above.

6. Update the database username and password in `DBConnection.java`.

7. Run the project on Apache Tomcat.

8. Open the application in your browser:

```
http://localhost:8080/EmployeeManagementServlet/
```

---

## 📄 Available Operations

| Operation | Status |
|----------|--------|
| Add Employee | ✅ Implemented |
| View Employees | ✅ Implemented |
| Delete Employee | ✅ Implemented |

---

## 📚 Concepts Used

- Java Servlets
- JDBC
- MySQL Database Connectivity
- CRUD Operations
- MVC Architecture
- Object-Oriented Programming (OOP)
- HTML Forms

---

## 📸 Project Workflow

1. Launch the application.
2. Add a new employee.
3. View all employee records.
4. Delete an employee record when needed.

---

## 🔮 Future Enhancements

- Update Employee
- Search Employee
- JSP-based User Interface
- Bootstrap Integration
- Form Validation
- User Authentication

---

## 👩‍💻 Author

**Deekshitha Tharigonda**

GitHub: https://github.com/Tharigondadeekshitha

---

## 📜 License

This project is developed for learning and educational purposes.