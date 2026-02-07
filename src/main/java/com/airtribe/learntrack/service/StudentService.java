package com.airtribe.learntrack.service;

import com.airtribe.learntrack.customException.EntityNotFoundException;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.utils.IdGenerator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StudentService {

    private final List<Student> studentList = new ArrayList<>();


    public void addStudent(String firstName, String lastName, String batch, String email){
        Student student = new Student(IdGenerator.nextStudentId(), firstName, lastName, batch, email);
        studentList.add(student);
    }

    public void addStudent(String firstName, String lastName, String batch){
        Student student = new Student(IdGenerator.nextStudentId(), firstName, lastName, batch);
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

    public Student findStudentById(int id) {
        for (Student student : studentList) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student not found with id: " + id);
    }

    public boolean validateStudentId(int id){
        try{
            Student student = findStudentById(id);
            return true;
        } catch (EntityNotFoundException e){
            return false;
        }
    }

    public void deactivateStudent(int id){
        Student student = findStudentById(id);
        student.setActive(false);
    }

    public void activateStudent(int id){
        Student student = findStudentById(id);
        student.setActive(true);
    }

    public boolean isStudentActive(int id){
        Student student = findStudentById(id);
        return student.isActive();
    }
}
