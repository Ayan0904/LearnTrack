package com.airtribe.learntrack.entity;

public class Student {
    private final int id;
    private String firstName;
    private String lastName;
    private String batch;
    private String email;
    private boolean active;


    // Constructor overloading

    public Student(int id, String firstName, String lastName, String batch, String email) {

        // constructor chaining

        this(id, firstName, lastName, batch);
        this.email = email;
    }

    public Student(int id, String firstName, String lastName, String batch) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.batch = batch;
        this.active = true;
    }


    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isActive() {
        return active;
    }

    public String getBatch() {
        return batch;
    }

    public String getEmail() {
        return email;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public int getId() {
        return id;
    }


}
