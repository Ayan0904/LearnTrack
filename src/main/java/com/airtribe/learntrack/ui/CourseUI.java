package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.customException.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CourseUI {

    private final Scanner scanner;
    private final CourseService courseService;

    public CourseUI(Scanner scanner, CourseService courseService) {
        this.scanner = scanner;
        this.courseService = courseService;
    }

    public void showMenu() {
        while(true) {
            try {
                System.out.println("\n--- Course Management ---");
                System.out.println("1. Add Course");
                System.out.println("2. View All Courses");
                System.out.println("3. Activate Course");
                System.out.println("4. Deactivate Course");
                System.out.println("0. Back");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> addCourse();
                    case 2 -> courseService.listCourses();
                    case 3 -> activateCourse();
                    case 4 -> deactivateCourse();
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

    private void addCourse() {
        System.out.print("Course Name: ");
        String name = scanner.nextLine();

        System.out.print("Description: ");
        String desc = scanner.nextLine();
        try {
            System.out.print("Duration (weeks): ");
            int duration = scanner.nextInt();
            scanner.nextLine();
            courseService.addCourse(name, desc, duration);
        } catch (InputMismatchException e){
            System.out.println("Error adding Course, duration must be in integer ");
            scanner.nextLine();
            return;
        }
        System.out.println("Course added.");
    }


    private void deactivateCourse() {
        System.out.print("Course ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        courseService.deactivateCourse(id);
        System.out.println("Course deactivated.");
    }

    private void activateCourse(){
        System.out.print("Course ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        courseService.activateCourse(id);
        System.out.println("Course activated");
    }
}
