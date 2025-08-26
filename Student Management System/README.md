
# Student Management System 

## 📌 Overview

The **Student Management System (SMS)** is a Java-based desktop application built with **Swing** for managing student records and user authentication.
It supports **role-based access control** for admins, teachers, and students. The application uses **MySQL** for persistent storage and provides a user-friendly interface with a split-pane layout for input forms and student data tables.

---

## ✨ Features

### 🔑 Role-Based Access

* **Admin**

    * Add, update, delete, and view student records
    * Register new users (admins, teachers, students)
* **Teacher**

    * Update and view student records
* **Student**

    * View their own details (non-editable)

### 🔒 User Authentication

* Login system with **username** and **password**
* Currently plain-text (development use only)
* Recommended: **BCrypt hashing** for production

### 🧑‍🎓 Student Management

* **CRUD operations** (Create, Read, Update, Delete)
* Student fields: `ID`, `Name`, `Grade`, `Section`

### 🖥️ Swing Interface

* **Login Screen** – user authentication
* **Register Screen** – admin-only user registration
* **Main Screen** (split-pane layout):

    * **Left Panel** – input form with Add, Update, Delete, Clear buttons
    * **Right Panel** – student records table (clicking a row auto-fills the form)

### 🗄️ Database

* MySQL used to store:

    * User accounts
    * Student data

---

## 📂 Project Structure

```
Student Management System/
├── src/
│   ├── Backend/
│   │   ├── Database.java          # MySQL database connection
│   │   ├── Student.java           # Student entity
│   │   ├── StudentManager.java    # Handles student CRUD
│   │   ├── User.java              # User entity
│   │   ├── UserDAO.java           # User authentication & registration
│   ├── Frontend/
│   │   ├── Main.java              # Entry point
│   │   ├── LoginFrame.java        # Login interface
│   │   ├── RegisterFrame.java     # Registration interface
│   │   ├── MainFrame.java         # Main UI (split-pane)
│   │   ├── LeftPanel.java         # Student form
│   │   ├── RightPanel.java        # Student table
├── lib/
│   └── mysql-connector-java-8.0.x.jar  # JDBC driver
├── README.md
```

---

## ⚙️ Prerequisites

* **Java**: JDK 8 or higher
* **MySQL**: 5.7 or higher (running on `localhost:3306`)
* **IDE**: IntelliJ IDEA, Eclipse, or VS Code
* **MySQL Connector**: `mysql-connector-java-8.0.x.jar`

---

## 🚀 Setup Instructions

### 1️⃣ Clone the Project

```bash
git clone <repository-url>
```

### 2️⃣ Set Up MySQL Database

Run the following SQL script:

```sql
CREATE DATABASE StudentManagementSystem;
USE StudentManagementSystem;

CREATE TABLE users (
  id INT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(50) UNIQUE NOT NULL,
  full_name VARCHAR(100),
  role ENUM('admin', 'teacher', 'student') NOT NULL,
  password VARCHAR(50) NOT NULL
);

CREATE TABLE student (
  id VARCHAR(50) PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  grade FLOAT NOT NULL,
  section INT NOT NULL
);

-- Sample data
INSERT INTO users (username, full_name, role, password)
VALUES ('admin', 'Admin User', 'admin', '123456');
```

Update database credentials in **`src/Backend/Database.java`**:

```java
private static final String URL = "jdbc:mysql://localhost:3306/StudentManagementSystem?useSSL=false&serverTimezone=UTC";
private static final String USER = "root";
private static final String PASSWORD = "123456";
```

### 3️⃣ Add Dependencies

* Download MySQL Connector JAR
* Add to project:

    * **IntelliJ**: File → Project Structure → Modules → Dependencies → `+` → JARs or directories
    * **Eclipse**: Right-click → Build Path → Add External JARs

Place it inside the **lib/** folder for portability.

### 4️⃣ Run the Application

* Open in your IDE
* Set `src/Frontend/Main.java` as the **main class**
* Run the project

✅ Default credentials:

* Admin → `admin / 123456`

---

## 🎮 Usage

### Login

* Enter username & password → proceed to main interface

### Main Interface

* **Admins**: Full access (add, update, delete students, register users)
* **Teachers**: Update & view students
* **Students**: View own details

### User Registration (Admin only)

* Click **Register User** in top panel
* Enter username, name, role, password
* Save new user

---

## 📊 Role Permissions

| Role    | Add Student | Update Student | Delete Student | View Students | Register Users |
| ------- | ----------- | -------------- | -------------- | ------------- | -------------- |
| Admin   | ✅           | ✅              | ✅              | ✅             | ✅              |
| Teacher | ❌           | ✅              | ❌              | ✅             | ❌              |
| Student | ❌           | ❌              | ❌              | Own only      | ❌              |

---

## ⚠️ Notes

* **Passwords**: Currently plain-text → use **BCrypt** in production
* **Student–User Link**: Currently uses `users.username = student.id`

    * Better: Add `user_id` foreign key in student table

```sql
ALTER TABLE student ADD user_id INT;
ALTER TABLE student ADD FOREIGN KEY (user_id) REFERENCES users(id);
```

---

## 🔮 Future Enhancements

* Add **password hashing (BCrypt)**
* Improve UI (icons, modern GUI builders)
* Migrate to **Spring Boot** (web-based version)

---

## 🛠️ Troubleshooting

* **SQLException** → Check MySQL running & credentials
* **Blank Table** → Ensure student table has data
* **Student details missing** → Verify `username = student.id`
* **Register button not visible** → Only admins can see it

---

## 📚 Resources

* [Java Swing Tutorial](https://docs.oracle.com/javase/tutorial/uiswing/)
* [MySQL Connector](https://dev.mysql.com/downloads/connector/j/)

---

## 📬 Contact

For questions or issues, contact the project maintainer or open an issue in the repository.

---