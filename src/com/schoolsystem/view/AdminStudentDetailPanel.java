package com.schoolsystem.view;

import com.schoolsystem.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Optional;

public class AdminStudentDetailPanel extends JPanel {
    private MainFrame mainFrame;
    private Student student;

    private JLabel studentNameLabel;
    private JTable courseTable;
    private JTable gradeTable;
    private DefaultTableModel gradeTableModel; // Make it accessible
    private JButton addGradeButton;
    private JButton removeStudentButton;
    private JButton backButton;

    public AdminStudentDetailPanel(MainFrame mainFrame, Student student) {
        this.mainFrame = mainFrame;
        this.student = student;
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Student Details: " + student.getUsername(), SwingConstants.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        JPanel detailPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        detailPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        studentNameLabel = new JLabel("Name: " + student.getUsername());
        detailPanel.add(studentNameLabel);

        // Registered Courses
        detailPanel.add(new JLabel("Registered Courses:"));
        String[] courseColumnNames = {"Course Code", "Course Name"};
        DefaultTableModel courseTableModel = new DefaultTableModel(courseColumnNames, 0);
        courseTable = new JTable(courseTableModel);
        student.getRegisteredCourses().forEach(course ->
            courseTableModel.addRow(new Object[]{course.getCourseCode(), course.getCourseName()})
        );
        detailPanel.add(new JScrollPane(courseTable));

        // Grades
        detailPanel.add(new JLabel("Grades:"));
        String[] gradeColumnNames = {"Course", "Grade"};
        gradeTableModel = new DefaultTableModel(gradeColumnNames, 0);
        gradeTable = new JTable(gradeTableModel);
        loadGrades(); // Load initial grades
        detailPanel.add(new JScrollPane(gradeTable));

        add(detailPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        addGradeButton = new JButton("Add Grade");
        buttonPanel.add(addGradeButton);
        removeStudentButton = new JButton("Remove Student");
        buttonPanel.add(removeStudentButton);
        backButton = new JButton("Back to Student List");
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public JButton getAddGradeButton() {
        return addGradeButton;
    }

    public JButton getRemoveStudentButton() {
        return removeStudentButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public Student getStudent() {
        return student;
    }

    // Method to refresh grades table
    public void loadGrades() {
        gradeTableModel.setRowCount(0); // Clear existing data
        student.getGrades().forEach(grade ->
            gradeTableModel.addRow(new Object[]{grade.getCourse().getCourseName(), grade.getGrade()})
        );
    }
}