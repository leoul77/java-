package com.schoolsystem.model;

import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private List<Course> registeredCourses;
    private List<Grade> grades;

    public Student(String username, String password) {
        super(username, password, "student");
        this.registeredCourses = new ArrayList<>();
        this.grades = new ArrayList<>();
    }

    public List<Course> getRegisteredCourses() {
        return registeredCourses;
    }

    public void registerCourse(Course course) {
        registeredCourses.add(course);
    }

    public List<Grade> getGrades() {
        return grades;
    }

    public void addGrade(Grade grade) {
        grades.add(grade);
    }
}
