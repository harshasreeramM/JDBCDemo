package com.tonybro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/student_db";
        String userName = System.getenv("DB_USERNAME");
        String password = System.getenv("DB_PASSWORD");

        if (userName == null || userName.isBlank()
                || password == null || password.isBlank()) {
            System.err.println("ERROR: Database username or password is missing.");
            System.exit(1);
        }

        try (
                Connection connection = DriverManager.getConnection(url, userName, password);
                Statement statement = connection.createStatement();) {
            String query = """
                        CREATE TABLE IF NOT EXISTS students (
                        id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        name VARCHAR(50) NOT NULL,
                        email VARCHAR(100) NOT NULL UNIQUE,
                        age INT
                        )
                    """;

            statement.executeUpdate(query);

            System.out.println("students Table Created Successfully");

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}