
# Design Notes – LearnTrack

This document explains key design decisions made in the LearnTrack project.

---

## 1. Why ArrayList was used instead of array

ArrayList was chosen because:
- Unlike arrays whose size has to be fixed, allows to dynamically resize as we keep adding elements.
- It simplifies add and remove operations
- More suitable for managing unknown or changing numbers of students, courses, and enrollments
---

## 2. Use of static members

Static members were used where shared behavior or data was required:

- generating Id's for students, courses and enrollments.

---

## 3. Use of inheritance and its benefits

Inheritance was introduced using a simple hierarchy:

- `Person` → base class
- `Student` and `Trainer` → subclasses

Benefits gained:
- Code reuse for common fields like `id`, `firstName`, `lastName`, and `email`
- Cleaner design by avoiding duplication
- Demonstration of method overriding using `getDisplayName()`
- Polymorphism by calling overridden methods using a `Person` reference

---

## 4. Clean Code practices followed

- Methods are short and focused on a single responsibility
- Meaningful method names such as:
  - `addStudent`
  - `getCourseById`
  - `listEnrollmentsByStudent`
- Clear package separation (UI, service, entity)
- No business logic inside UI classes
- Consistent naming conventions and formatting

---