# Java-MySQL-Student-Manager
A Java-based Student Management System using MySQL and JDBC, featuring secure CRUD operations and transaction management
# Java-MySQL-Student-Manager

## Project Overview

Build a Java + MySQL Management System that connects a Java command-line application to a real-world relational database using JDBC.

This project focuses on implementing database connectivity, secure CRUD operations, and transaction management using Java and MySQL.

## Technologies Used
- Java
- MySQL
- JDBC (Java Database Connectivity)
- SQL
- Visual Studio Code

## Key Features
- Java–MySQL database connectivity
- Add new student records
- View all student records
- Search student details
- Update existing student information
- Delete student records
- Secure database operations using PreparedStatement
- Transaction management using Commit and Rollback
- Exception handling

## Database Design

**Database Name:** `student_management`

**Table Name:** `students`

| Column | Data Type |
|---|---|
| student_id | INT (Primary Key) |
| name | VARCHAR(100) |
| email | VARCHAR(100) |
| department | VARCHAR(50) |
| age | INT |
| phone | VARCHAR(15) |

## Application Workflow

1. User interacts with the Java CLI.
2. Java communicates with MySQL through JDBC.
3. MySQL executes the requested SQL queries.
4. Database results are returned and displayed in the Java application.

## Learning Outcomes
- Understanding JDBC architecture.
- Connecting Java applications to MySQL.
- Performing database CRUD operations.
- Implementing secure SQL queries.
- Managing database transactions.
- Handling database exceptions.

## Project Status
In Development 🚀

## Author
Developed as part of Java Database & JDBC practical learning.
