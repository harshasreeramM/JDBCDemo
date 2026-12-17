# Student Management System

A console-based student record management application built with Core Java, JDBC, Maven, and PostgreSQL. It provides basic CRUD operations and stores student records in a PostgreSQL database.

## Features

- Add a student
- Find a student by ID
- List all students
- Update a student's name, email, and age
- Delete a student
- Automatically create the `students` table if it does not exist

## Technology

- Java 17
- JDBC
- PostgreSQL
- Maven

## Prerequisites

- JDK 17 or later
- Apache Maven
- PostgreSQL running locally on port `5432`

## Database Setup

Create the database before running the application:

```sql
CREATE DATABASE student_db;
```

The application connects using:

```text
jdbc:postgresql://localhost:5432/student_db
```

Set your PostgreSQL credentials as environment variables. The application reads `DB_USERNAME` and `DB_PASSWORD`; credentials should not be hardcoded in the source.

### PowerShell

```powershell
$env:DB_USERNAME="your_postgres_username"
$env:DB_PASSWORD="your_postgres_password"
```

### Command Prompt

```bat
set DB_USERNAME=your_postgres_username
set DB_PASSWORD=your_postgres_password
```

Run the Maven commands from the same terminal session where these variables are set.

## Build and Run

From the project root:

```powershell
mvn clean test
mvn exec:java
```

There are currently no automated tests, so `mvn clean test` verifies that the application compiles.

After connecting to the database and ensuring the table exists, the application displays a menu:

```text
Student Management System
1. Add student
2. Find student by ID
3. List all students
4. Update student
5. Delete student
0. Exit
```

Choose an option by entering its number. Student IDs must be positive numbers. Name and email are required; age is optional. Leaving the age blank when adding or updating a student stores it as `NULL`.

## Database Schema

The application creates this table if it does not already exist:

| Column | PostgreSQL type | Constraints |
| --- | --- | --- |
| `id` | `BIGINT` | Generated identity, primary key |
| `name` | `VARCHAR(50)` | Not null |
| `email` | `VARCHAR(100)` | Not null, unique |
| `age` | `INTEGER` | Nullable |

## Project Structure

```text
src/
└── main/
    └── java/
        └── com/tonybro/
            ├── Main.java
            ├── model/
            │   └── Student.java
            └── repository/
                └── StudentRepository.java
```

## Troubleshooting

- **Database username or password is missing:** Set both environment variables in the terminal where you run Maven.
- **Connection refused:** Make sure PostgreSQL is running and listening on `localhost:5432`.
- **Database `student_db` does not exist:** Create it using the SQL command in Database Setup.
- **Authentication failed:** Check the PostgreSQL credentials in `DB_USERNAME` and `DB_PASSWORD`.
- **Duplicate email:** Each student's email must be unique.
