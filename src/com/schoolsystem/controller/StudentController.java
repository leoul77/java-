package com.schoolsystem.controller;

import com.schoolsystem.DataStore;
import com.schoolsystem.model.Course;
import com.schoolsystem.model.Grade;
import com.schoolsystem.model.Student;
import com.schoolsystem.view.MainFrame;
import com.schoolsystem.view.StudentDashboard;

import javax.swing.*;
import java.util.List;

public class StudentController {
    private StudentDashboard studentDashboard;
    private Student student;
    private MainFrame mainFrame; // Added MainFrame reference

    public StudentController(StudentDashboard studentDashboard, MainFrame mainFrame) { // Updated constructor
        this.studentDashboard = studentDashboard;
        this.student = studentDashboard.getStudent();
        this.mainFrame = mainFrame;
        initController();
    }

    private void initController() {
        studentDashboard.getRegisterCourseButton().addActionListener(e -> registerCourse());
        studentDashboard.getViewGradesButton().addActionListener(e -> studentDashboard.loadStudentData()); // Call refresh method
        studentDashboard.getLogoutButton().addActionListener(e -> mainFrame.showPanel(MainFrame.LOGIN_PANEL));
    }

    private void registerCourse() {
        Object[] courses = DataStore.courses.toArray();
        Course selectedCourse = (Course) JOptionPane.showInputDialog(
                studentDashboard,
                "Select a course to register:",
                "Course Registration",
                JOptionPane.PLAIN_MESSAGE,
                null,
                courses,
                courses[0]
        );

        if (selectedCourse != null) {
            student.registerCourse(selectedCourse);
            JOptionPane.showMessageDialog(studentDashboard, "Successfully registered for " + selectedCourse.getCourseName());
        }
    }

    private void viewGrades() {
        List<Grade> grades = student.getGrades();
        if (grades.isEmpty()) {
            JOptionPane.showMessageDialog(studentDashboard, "You have no grades.");
            return;
        }

        StringBuilder gradesString = new StringBuilder();
        for (Grade grade : grades) {
            gradesString.append(grade.getCourse().getCourseName())
                    .append(": ")
                    .append(grade.getGrade())
                    .append("\n");
        }
        JOptionPane.showMessageDialog(studentDashboard, gradesString.toString(), "Your Grades", JOptionPane.INFORMATION_MESSAGE);
    }
}
