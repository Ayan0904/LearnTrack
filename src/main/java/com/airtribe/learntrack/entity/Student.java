package com.airtribe.learntrack.entity;

public class Student extends Person{
    private String batch;
    private boolean active;


    public Student(int id,String firstName, String lastName, String batch, String email) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    public Student(int id, String firstName, String lastName, String batch) {
        super(id, firstName, lastName);
        this.batch = batch;
        this.active = true;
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

    @Override
    public String getDisplayName() {
        return "Student : " + super.getDisplayName() + " , Batch: " + batch;
    }


}
