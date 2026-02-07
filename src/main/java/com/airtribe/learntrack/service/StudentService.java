package com.airtribe.learntrack.service;

import com.airtribe.learntrack.customException.EntityNotFoundException;
import com.airtribe.learntrack.entity.Student;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StudentService {

    private List<Student> studentList = new ArrayList<>();

    public void addStudent(Student student) {
        studentList.add(student);
    }

    public void updateStudent(int id, String newEmail, String newBatch) {
        Student student = findStudentById(id);
        student.setEmail(newEmail);
        student.setBatch(newBatch);
    }

    public void updateStudent(int id, String newEmail){
        Student student = findStudentById(id);
        student.setEmail(newEmail);
    }


    public void removeStudent(int id) {
        Iterator<Student> iterator = studentList.iterator();
        boolean removed = false;

        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getId() == id) {
                iterator.remove();
                removed = true;
                break;
            }
        }

        if (!removed) {
            throw new EntityNotFoundException("Student not found with id: " + id);
        }
    }

    public void listStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Student student : studentList) {
            System.out.println(student.getDisplayName());
        }
    }

    private Student findStudentById(int id) {
        for (Student student : studentList) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student not found with id: " + id);
    }
}
