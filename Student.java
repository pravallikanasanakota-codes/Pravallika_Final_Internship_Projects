package com.collegeadmission.model;

public class Student {
    private int studentId;
    private String firstName;
    private String lastName;
    private String email;
    private double hsPercentage;
    private double entranceScore;

    // ✅ Constructor used when adding new student (without ID)
    public Student(String firstName, String lastName, String email, double hsPercentage, double entranceScore) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.hsPercentage = hsPercentage;
        this.entranceScore = entranceScore;
    }

    // ✅ Constructor used when reading from DB (with ID)
    public Student(int studentId, String firstName, String lastName, String email, double hsPercentage, double entranceScore) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.hsPercentage = hsPercentage;
        this.entranceScore = entranceScore;
    }

    // ✅ Getters
    public int getStudentId() { return studentId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public double getHsPercentage() { return hsPercentage; }
    public double getEntranceScore() { return entranceScore; }

    @Override
    public String toString() {
        return String.format("%-5d %-10s %-10s %-20s %-10.2f %-10.2f",
            studentId, firstName, lastName, email, hsPercentage, entranceScore);
    }
}
