package com.example.oop_proj;

public class Student {
    private String studentId;
    private String firstName;
    private String lastName;
    private String course;
    private int yearLevel;

    public Student(String studentId, String firstName, String lastName, String course, int yearLevel) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.course = course;
        this.yearLevel = yearLevel;
    }

    public String getStudentId() { return studentId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getCourse() { return course; }
    public int getYearLevel() { return yearLevel; }
}