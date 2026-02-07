package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.customException.EntityNotFoundException;
import com.airtribe.learntrack.service.StudentService;

import java.util.Scanner;

public class StudentUI {

    private final Scanner scanner;
    private final StudentService studentService;

    public StudentUI(Scanner scanner, StudentService studentService) {
        this.scanner = scanner;
        this.studentService = studentService;
    }

    public void showMenu() {
        while(true) {
            try {
                System.out.println("\n--- Student Management ---");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Search Student by ID");
                System.out.println("4. Deactivate Student");
                System.out.println("5. Activate Student");
                System.out.println("0. Back");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> studentService.listStudents();
                    case 3 -> searchStudent();
                    case 4 -> deactivateStudent();
                    case 5 -> activateStudent();
                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Invalid option.");
                }
            } catch (EntityNotFoundException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                scanner.nextLine();
            }
        }
    }

    private void addStudent() {
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Batch: ");
        String batch = scanner.nextLine();

        studentService.addStudent(firstName, lastName, batch, email);
        System.out.println("Student added successfully.");
    }

    private void searchStudent() {
        System.out.print("Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println(studentService.findStudentById(id).getDisplayName());
    }

    private void deactivateStudent() {
        System.out.print("Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        studentService.deactivateStudent(id);
        System.out.println("Student deactivated.");
    }

    private void activateStudent(){
        System.out.print("Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        studentService.activateStudent(id);
        System.out.println("Student activated");
    }
}
