# JDBC Demo

A simple Java 17 and Maven application that connects to PostgreSQL and creates a `students` table.

## Prerequisites

- Java 17 or later
- Apache Maven
- PostgreSQL running locally on port `5432`
- A PostgreSQL database named `student_db`

## Database Setup

Create the database in PostgreSQL:

```sql
CREATE DATABASE student_db;
```

The application reads database credentials from environment variables:

- `DB_USERNAME`
- `DB_PASSWORD`

Set them in PowerShell:

```powershell
$env:DB_USERNAME="your_postgres_username"
$env:DB_PASSWORD="your_postgres_password"
```

For Command Prompt:

```bat
set DB_USERNAME=your_postgres_username
set DB_PASSWORD=your_postgres_password
```

The JDBC connection URL is:

```text
jdbc:postgresql://localhost:5432/student_db
```

## Build and Run

From the project root, compile the application:

```powershell
mvn clean compile
```

Run it with Maven:

```powershell
mvn exec:java
```

A successful run prints:

```text
students Table Created Successfully
```

## Created Table

The application creates the following table if it does not already exist:

| Column | PostgreSQL Type | Constraints |
| --- | --- | --- |
| `id` | `BIGINT` | Auto-generated identity, primary key |
| `name` | `VARCHAR(50)` | Not null |
| `email` | `VARCHAR(100)` | Not null, unique |
| `age` | `INTEGER` | Optional |

## Troubleshooting

- `Database username or password is missing`: Set both environment variables and run the Maven command from the same terminal session.
- `Connection refused`: Confirm that PostgreSQL is running and listening on `localhost:5432`.
- `database "student_db" does not exist`: Create the database using the SQL command in Database Setup.
- Authentication errors: Verify the PostgreSQL username and password.
