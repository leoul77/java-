package com.schoolsystem;

import com.schoolsystem.model.Admin;
import com.schoolsystem.model.Course;
import com.schoolsystem.model.Student;
import com.schoolsystem.model.User;

import java.util.ArrayList;
import java.util.List;

public class DataStore {
    public static List<User> users = new ArrayList<>();
    public static List<Course> courses = new ArrayList<>();

    static {
        // Add a default admin
        users.add(new Admin("admin", "admin"));

        // Add some courses
        courses.add(new Course("Introduction to Computer Science", "CS101"));
        courses.add(new Course("Data Structures", "CS201"));
        courses.add(new Course("Algorithms", "CS301"));
        courses.add(new Course("Database Systems", "CS401"));
    }
}
