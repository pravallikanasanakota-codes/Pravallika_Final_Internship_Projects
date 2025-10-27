package com.collegeadmission.model;

public class Course {
    private int courseId;
    private String courseName;
    private String duration;
    private int seats;

    public Course(String courseName, String duration, int seats) {
        this.courseName = courseName;
        this.duration = duration;
        this.seats = seats;
    }

    public Course(int courseId, String courseName, String duration, int seats) {
        this(courseName, duration, seats);
        this.courseId = courseId;
    }

    public int getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public String getDuration() { return duration; }
    public int getSeats() { return seats; }

    @Override
    public String toString() {
        return String.format("%-5d %-30s %-10s %-5d", courseId, courseName, duration, seats);
    }
}
