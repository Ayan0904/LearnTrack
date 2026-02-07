package com.airtribe.learntrack;

import com.airtribe.learntrack.customException.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.ui.CourseUI;
import com.airtribe.learntrack.ui.EnrollmentUI;
import com.airtribe.learntrack.ui.StudentUI;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService =
                new EnrollmentService(studentService, courseService);

        StudentUI studentUI = new StudentUI(scanner, studentService);
        CourseUI courseUI = new CourseUI(scanner, courseService);
        EnrollmentUI enrollmentUI =
                new EnrollmentUI(scanner, enrollmentService);

        boolean exit = false;

        while (!exit) {
            System.out.println("\n=== LearnTrack Main Menu ===");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("0. Exit");

            try {
                System.out.print("Enter choice : ");
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> studentUI.showMenu();
                    case 2 -> courseUI.showMenu();
                    case 3 -> enrollmentUI.showMenu();
                    case 0 -> exit = true;
                    default -> System.out.println("Invalid option.");
                }
            } catch (EntityNotFoundException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                scanner.nextLine();
            }
        }

        System.out.println("Exiting LearnTrack...");
    }
}
