package com.tonybro;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.tonybro.model.Student;
import com.tonybro.repository.StudentRepository;

public class Main {
    public static void main(String[] args) {
        StudentRepository repository = new StudentRepository();

        try {
            repository.init(System.getenv("DB_USERNAME"), System.getenv("DB_PASSWORD"));
        } catch (IllegalArgumentException ex) {
            System.err.println(ex.getMessage());
            return;
        } catch (SQLException ex) {
            System.err.println("Could not initialize the database: " + ex.getMessage());
            return;
        }

        System.out.println("students Table Created Successfully");

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readMenuChoice(scanner);

                try {
                    switch (choice) {
                        case 1 -> createStudent(scanner, repository);
                        case 2 -> findStudent(scanner, repository);
                        case 3 -> listStudents(repository);
                        case 4 -> updateStudent(scanner, repository);
                        case 5 -> deleteStudent(scanner, repository);
                        case 0 -> {
                            running = false;
                            System.out.println("Goodbye.");
                        }
                        default -> System.out.println("Choose an option from 0 to 5.");
                    }
                } catch (SQLException ex) {
                    System.err.println("Database operation failed: " + ex.getMessage());
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Student Management System");
        System.out.println("1. Add student");
        System.out.println("2. Find student by ID");
        System.out.println("3. List all students");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }

    private static int readMenuChoice(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.out.print("Enter a number from 0 to 5: ");
            }
        }
    }

    private static void createStudent(Scanner scanner, StudentRepository repository) throws SQLException {
        String name = readRequired(scanner, "Name: ");
        String email = readRequired(scanner, "Email: ");
        Integer age = readAge(scanner);
        int affected = repository.createStudent(new Student(name, email, age));
        System.out.println(affected == 1 ? "Student created." : "No student was created.");
    }

    private static void findStudent(Scanner scanner, StudentRepository repository) throws SQLException {
        long id = readPositiveId(scanner);
        Student student = repository.getStudent(id);
        System.out.println(student == null ? "Student not found." : student);
    }

    private static void listStudents(StudentRepository repository) throws SQLException {
        List<Student> students = repository.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        students.forEach(System.out::println);
    }

    private static void updateStudent(Scanner scanner, StudentRepository repository) throws SQLException {
        long id = readPositiveId(scanner);
        String name = readRequired(scanner, "New name: ");
        String email = readRequired(scanner, "New email: ");
        Integer age = readAge(scanner);
        int affected = repository.updateStudent(new Student(id, name, email, age));
        System.out.println(affected == 1 ? "Student updated." : "Student not found.");
    }

    private static void deleteStudent(Scanner scanner, StudentRepository repository) throws SQLException {
        long id = readPositiveId(scanner);
        int affected = repository.deleteStudent(id);
        System.out.println(affected == 1 ? "Student deleted." : "Student not found.");
    }

    private static String readRequired(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isBlank()) {
                return input;
            }
            System.out.println("This value is required.");
        }
    }

    private static long readPositiveId(Scanner scanner) {
        while (true) {
            System.out.print("Student ID: ");
            String input = scanner.nextLine().trim();
            try {
                long id = Long.parseLong(input);
                if (id > 0) {
                    return id;
                }
            } catch (NumberFormatException ex) {
                // Prompt again for an integer ID.
            }
            System.out.println("Enter a positive numeric ID.");
        }
    }

    private static Integer readAge(Scanner scanner) {
        while (true) {
            System.out.print("Age (optional, press Enter to leave blank): ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return null;
            }
            try {
                return Integer.valueOf(input);
            } catch (NumberFormatException ex) {
                System.out.println("Enter a whole number or leave the age blank.");
            }
        }
    }
}
