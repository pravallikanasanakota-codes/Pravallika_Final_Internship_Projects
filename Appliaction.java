package com.collegeadmission.model;

public class Appliaction {
    private int appId;
    private int studentId;
    private int courseId;
    private String status;

    public Appliaction(int studentId, int courseId, String status) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.status = status;
    }

    public Appliaction(int appId, int studentId, int courseId, String status) {
        this(studentId, courseId, status);
        this.appId = appId;
    }

    public int getAppId() { return appId; }
    public int getStudentId() { return studentId; }
    public int getCourseId() { return courseId; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return String.format("%-5d %-8d %-8d %-10s", appId, studentId, courseId, status);
    }
}

