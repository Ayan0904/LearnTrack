# LearnTrack – Student & Course Management System

LearnTrack is a console-based Student & Course Management System built using Core Java.
It allows administrators to manage students, courses, and enrollments through a
menu-driven console interface.

The project is designed to practice Java fundamentals including:
- Classes, objects, and constructors
- Encapsulation, inheritance, and method overriding
- Collections using ArrayList
- Exception handling
- Clean, modular code structure

All data is stored in memory and no database or file system is used.

---

## Features

### Student Management
- Add new student
- View all students
- Search student by ID
- Deactivate a student (soft delete)

### Course Management
- Add new course
- View all courses
- Activate / Deactivate a course

### Enrollment Management
- Enroll a student into a course
- View enrollments for a student
- Mark enrollment as ACTIVE, COMPLETED, or CANCELLED

---

## Project Structure

com.airtribe.learntrack
│
├── entity → Student, Course, Enrollment, Person
├── service → StudentService, CourseService, EnrollmentService
├── ui → Main, StudentUI, CourseUI, EnrollmentUI
├── exception → EntityNotFoundException
├── util → (optional helper classes)
└── docs → Design_Notes.md


## How to Compile and Run

### Compile
From the project root directory:
javac com/airtribe/learntrack/ui/Main.java

### Run 
java com.airtribe.learntrack.ui.Main
