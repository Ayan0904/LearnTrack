package com.airtribe.learntrack.ui;


import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class IdGenerator {
    private static final AtomicInteger studentId = new AtomicInteger(1);
    private static final AtomicInteger trainerId = new AtomicInteger(1);
    private static final AtomicInteger courseId = new AtomicInteger(1);
    private static final AtomicInteger enrollmentId = new AtomicInteger(1);

    private IdGenerator(){
        // for no instantiation of this classs
    }

    public static int nextStudentId() {
        return studentId.getAndIncrement();
    }

    public static int nexTrainerId(){
        return trainerId.getAndIncrement();
    }

    public static int nextCourseId(){
        return courseId.getAndIncrement();
    }

    public static int nexEnrollmentId(){
        return enrollmentId.getAndIncrement();
    }



}
