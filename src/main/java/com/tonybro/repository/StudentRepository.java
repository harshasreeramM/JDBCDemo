package com.tonybro.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.tonybro.model.Student;

public class StudentRepository {

    private final String url = "jdbc:postgresql://localhost:5432/student_db";
    private String userName;
    private String password;

    public int createStudent(Student student) throws SQLException {
        validateStudent(student);

        String query = """
                INSERT INTO students(name, email, age)
                VALUES (?, ?, ?)
                """;
        try (Connection connection = DriverManager.getConnection(url, userName, password);
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setObject(3, student.getAge(), Types.INTEGER);

            return preparedStatement.executeUpdate();
        }
    }

    public Student getStudent(Long id) throws SQLException {
        validateId(id);

        String query = """
                SELECT id, name, email, age FROM students WHERE id = ?
                """;
        try (Connection connection = DriverManager.getConnection(url, userName, password);
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setLong(1, id);

            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    return mapToStudent(rs);
                }
            }
        }
        return null;
    }

    public List<Student> getAllStudents() throws SQLException {
        String query = """
                SELECT id, name, email, age FROM students
                """;
        try (Connection connection = DriverManager.getConnection(url, userName, password);
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ResultSet rs = preparedStatement.executeQuery()) {

            List<Student> students = new ArrayList<>();
            while (rs.next()) {
                students.add(mapToStudent(rs));
            }
            return students;
        }
    }

    private Student mapToStudent(ResultSet rs) throws SQLException {
        return new Student(
                rs.getLong("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getObject("age", Integer.class));
    }

    public int updateStudent(Student student) throws SQLException {
        validateStudent(student);
        validateId(student.getId());

        String query = """
                UPDATE students
                SET name = ?,
                    email = ?,
                    age = ?
                WHERE id = ?
                """;
        try (Connection connection = DriverManager.getConnection(url, userName, password);
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setObject(3, student.getAge(), Types.INTEGER);
            preparedStatement.setLong(4, student.getId());

            return preparedStatement.executeUpdate();
        }
    }

    public int deleteStudent(Long id) throws SQLException {
        validateId(id);

        String query = """
                DELETE FROM students
                WHERE id = ?
                """;
        try (Connection connection = DriverManager.getConnection(url, userName, password);
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setLong(1, id);
            return preparedStatement.executeUpdate();
        }
    }

    public void init(String userName, String password) throws SQLException {
        if (userName == null || userName.isBlank()
                || password == null || password.isBlank()) {
            throw new IllegalArgumentException("Database username or password is missing.");
        }

        this.userName = userName;
        this.password = password;
        createTable();
    }

    private void createTable() throws SQLException {
        String query = """
                CREATE TABLE IF NOT EXISTS students (
                    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                    name VARCHAR(50) NOT NULL,
                    email VARCHAR(100) NOT NULL UNIQUE,
                    age INT
                )
                """;

        try (Connection connection = DriverManager.getConnection(url, userName, password);
                Statement statement = connection.createStatement()) {
            statement.executeUpdate(query);
        }
    }

    private static void validateStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student must not be null.");
        }
        if (student.getName() == null || student.getName().isBlank()) {
            throw new IllegalArgumentException("Student name is required.");
        }
        if (student.getEmail() == null || student.getEmail().isBlank()) {
            throw new IllegalArgumentException("Student email is required.");
        }
    }

    private static void validateId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Student ID must be a positive number.");
        }
    }
}
