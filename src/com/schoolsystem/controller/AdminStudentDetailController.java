package com.schoolsystem.controller;

import com.schoolsystem.DataStore;
import com.schoolsystem.model.Course;
import com.schoolsystem.model.Grade;
import com.schoolsystem.model.Student;
import com.schoolsystem.view.AdminStudentDetailPanel;
import com.schoolsystem.view.MainFrame;

import javax.swing.*;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class AdminStudentDetailController {
    private AdminStudentDetailPanel adminStudentDetailPanel;
    private MainFrame mainFrame;
    private Student student;

    public AdminStudentDetailController(AdminStudentDetailPanel adminStudentDetailPanel, MainFrame mainFrame, Student student) {
        this.adminStudentDetailPanel = adminStudentDetailPanel;
        this.mainFrame = mainFrame;
        this.student = student;
        initController();
    }

    private void initController() {
        adminStudentDetailPanel.getAddGradeButton().addActionListener(e -> addGrade());
        adminStudentDetailPanel.getRemoveStudentButton().addActionListener(e -> removeStudent());
        adminStudentDetailPanel.getBackButton().addActionListener(e -> mainFrame.showPanel(MainFrame.ADMIN_STUDENT_LIST_PANEL));
    }

    private void addGrade() {
        List<Course> courses = DataStore.courses;
        if (courses.isEmpty()) {
            JOptionPane.showMessageDialog(adminStudentDetailPanel, "No courses available to add grades.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Object[] courseArray = courses.toArray();
        Course selectedCourse = (Course) JOptionPane.showInputDialog(
                adminStudentDetailPanel,
                "Select a course:",
                "Add Grade",
                JOptionPane.PLAIN_MESSAGE,
                null,
                courseArray,
                courseArray[0]
        );

        if (selectedCourse != null) {
            String gradeValue = JOptionPane.showInputDialog(adminStudentDetailPanel, "Enter grade for " + selectedCourse.getCourseName() + ":");
            if (gradeValue != null && !gradeValue.trim().isEmpty()) {
                student.addGrade(new Grade(selectedCourse, gradeValue));
                JOptionPane.showMessageDialog(adminStudentDetailPanel, "Grade added successfully!");
                adminStudentDetailPanel.loadGrades(); // Refresh only the grades table
            } else {
                JOptionPane.showMessageDialog(adminStudentDetailPanel, "Grade cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void removeStudent() {
        int confirm = JOptionPane.showConfirmDialog(adminStudentDetailPanel,
                "Are you sure you want to remove student " + student.getUsername() + "?", "Confirm Removal",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            DataStore.users.remove(student);
            JOptionPane.showMessageDialog(adminStudentDetailPanel, "Student removed successfully.");
            mainFrame.showPanel(MainFrame.ADMIN_STUDENT_LIST_PANEL); // Go back to student list
        }
    }
}
