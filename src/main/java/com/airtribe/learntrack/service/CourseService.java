package com.airtribe.learntrack.service;

import com.airtribe.learntrack.customException.EntityNotFoundException;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.utils.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private final List<Course> courses = new ArrayList<>();

    public void addCourse(String name, String description, int durationInWeeks) {
        Course course = new Course(
                IdGenerator.nextCourseId(),
                name,
                description,
                durationInWeeks
        );
        courses.add(course);
    }

    public void listCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        for (Course course : courses) {
            System.out.println("ID : "+
                    course.getId() + " , Course Name : " +
                            course.getCourseName() +
                            " , Active: " + course.isActive()
            );
        }
    }

    public Course getCourseById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course not found with id: " + id);
    }

    public boolean validateCourseId(int id){
        try{
            Course course = getCourseById(id);
            return true;
        } catch (EntityNotFoundException e){
            return false;
        }
    }

    public void activateCourse(int id){
        Course course = getCourseById(id);
        course.setActive(true);
    }

    public void deactivateCourse(int id){
        Course course = getCourseById(id);
        course.setActive(false);
    }

    public boolean isCourseActive(int id){
        Course course = getCourseById(id);
        return course.isActive();
    }
}
