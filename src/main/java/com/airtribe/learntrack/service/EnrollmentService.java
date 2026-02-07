package com.airtribe.learntrack.service;

import com.airtribe.learntrack.customException.EntityNotFoundException;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.utils.IdGenerator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    private final List<Enrollment> enrollments = new ArrayList<>();


    private final StudentService studentService;
    private final CourseService courseService;

    // Constructor injection
    public EnrollmentService(StudentService studentService,
                             CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public void enroll(int studentId, int courseId) {

        // Validate existence
        if(!studentService.validateStudentId(studentId)){
            System.out.println("Enrollment can't be done Student with student id "+ studentId+" not found");
            return;
        }
        if(!courseService.validateCourseId(courseId)){
            System.out.println("Enrollment can't be done Course with course id "+ courseId+" not found");
            return;
        }

        if(!studentService.isStudentActive(studentId)){
            System.out.println("Enrollment can't be done Student with student id "+ studentId+" not active");
            return;
        }

        if(!courseService.isCourseActive(courseId)){
            System.out.println("Enrollment can't be done Course with course id "+ courseId+" not active");
            return;
        }

        Enrollment enrollment = new Enrollment(
                IdGenerator.nexEnrollmentId(),
                studentId,
                courseId,
                LocalDate.now().toString(),
                EnrollmentStatus.ACTIVE
        );

        enrollments.add(enrollment);
    }

    public void listEnrollmentsByStudent(int studentId) {

        boolean found = false;

        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                System.out.println(
                        "Enrollment ID: " + enrollment.getId() +
                                " | Course ID: " + enrollment.getCourseId() +
                                " | Status: " + enrollment.getStatus()
                );
                found = true;
            }
        }

        if (!found) {
            System.out.println("No enrollments found for student id: " + studentId);
        }
    }

    public void updateStatus(int enrollmentId, EnrollmentStatus status) {
        Enrollment enrollment = getEnrollmentById(enrollmentId);
        enrollment.setStatus(status);
    }

    private Enrollment getEnrollmentById(int id) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == id) {
                return enrollment;
            }
        }
        throw new EntityNotFoundException(
                "Enrollment not found with id: " + id
        );
    }


}
