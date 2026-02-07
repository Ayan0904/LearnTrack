package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.ui.IdGenerator;

public class Person {
    private final int id;
    private String firstName;
    private String lastName;
    private String email;

    public Person(){
        this(0, null, null);
    }

    // constructor overloading
    public Person(int id, String firstName, String lastName, String email) {

        // constructor chaining
        this(id, firstName, lastName);
        this.email = email;
    }

    public Person(int id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getDisplayName() {
        return firstName + " " + lastName;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


}
