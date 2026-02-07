package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.customException.EntityNotFoundException;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.service.EnrollmentService;

import java.util.Scanner;

public class EnrollmentUI {

    private final Scanner scanner;
    private final EnrollmentService enrollmentService;

    public EnrollmentUI(Scanner scanner,
                        EnrollmentService enrollmentService) {
        this.scanner = scanner;
        this.enrollmentService = enrollmentService;
    }

    public void showMenu() {
        while(true) {
            try {
                System.out.println("\n--- Enrollment Management ---");
                System.out.println("1. Enroll Student");
                System.out.println("2. View Enrollments by Student");
                System.out.println("3. Update Enrollment Status");
                System.out.println("0. Back");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> enrollStudent();
                    case 2 -> viewEnrollments();
                    case 3 -> updateStatus();
                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Invalid option.");
                }
            }catch (EntityNotFoundException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                scanner.nextLine();
            }
        }
    }

    private void enrollStudent() {
        System.out.print("Student ID: ");
        int studentId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Course ID: ");
        int courseId = scanner.nextInt();
        scanner.nextLine();

        enrollmentService.enroll(studentId, courseId);
        System.out.println("Enrollment successful.");
    }

    private void viewEnrollments() {
        System.out.print("Student ID: ");
        int studentId = scanner.nextInt();
        scanner.nextLine();
        enrollmentService.listEnrollmentsByStudent(studentId);
    }

    private void updateStatus() {
        System.out.print("Enrollment ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Status (ACTIVE / COMPLETED / CANCELLED): ");
        String input = scanner.nextLine().toUpperCase();

        try {
            EnrollmentStatus status = EnrollmentStatus.valueOf(input);
            enrollmentService.updateStatus(id, status);
            System.out.println("Enrollment updated.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status. Please enter ACTIVE, COMPLETED, or CANCELLED.");
        }
    }
}
