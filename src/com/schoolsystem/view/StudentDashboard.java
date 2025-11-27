package com.schoolsystem.view;

import com.schoolsystem.controller.StudentController;
import com.schoolsystem.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class StudentDashboard extends JPanel {
    private JButton registerCourseButton;
    private JButton viewGradesButton;
    private JButton logoutButton;
    private Student student;
    private MainFrame mainFrame;
    private JTable registeredCoursesTable;
    private JTable gradesTable;
    private DefaultTableModel registeredCoursesTableModel;
    private DefaultTableModel gradesTableModel;


    public StudentDashboard(Student student, MainFrame mainFrame) {
        this.student = student;
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Welcome, " + student.getUsername() + "!", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        JPanel mainContentPanel = new JPanel(new GridLayout(2, 1, 10, 10)); // Two sections for courses and grades
        mainContentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Registered Courses Section
        JPanel coursesPanel = new JPanel(new BorderLayout());
        coursesPanel.add(new JLabel("Registered Courses:", SwingConstants.CENTER), BorderLayout.NORTH);
        String[] courseColumnNames = {"Course Code", "Course Name"};
        registeredCoursesTableModel = new DefaultTableModel(courseColumnNames, 0);
        registeredCoursesTable = new JTable(registeredCoursesTableModel);
        coursesPanel.add(new JScrollPane(registeredCoursesTable), BorderLayout.CENTER);
        mainContentPanel.add(coursesPanel);

        // Grades Section
        JPanel gradesPanel = new JPanel(new BorderLayout());
        gradesPanel.add(new JLabel("Your Grades:", SwingConstants.CENTER), BorderLayout.NORTH);
        String[] gradeColumnNames = {"Course", "Grade"};
        gradesTableModel = new DefaultTableModel(gradeColumnNames, 0);
        gradesTable = new JTable(gradesTableModel);
        gradesPanel.add(new JScrollPane(gradesTable), BorderLayout.CENTER);
        mainContentPanel.add(gradesPanel);

        add(mainContentPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        registerCourseButton = new JButton("Register for Course");
        buttonPanel.add(registerCourseButton);

        viewGradesButton = new JButton("Refresh Grades/Courses"); // Renamed to refresh
        buttonPanel.add(viewGradesButton);

        logoutButton = new JButton("Logout");
        buttonPanel.add(logoutButton);

        add(buttonPanel, BorderLayout.SOUTH);

        new StudentController(this, mainFrame);
        loadStudentData(); // Load data on initialization
    }

    public JButton getRegisterCourseButton() {
        return registerCourseButton;
    }

    public JButton getViewGradesButton() {
        return viewGradesButton;
    }

    public JButton getLogoutButton() {
        return logoutButton;
    }

    public Student getStudent() {
        return student;
    }

    // Method to load/refresh student data into tables
    public void loadStudentData() {
        // Clear existing data
        registeredCoursesTableModel.setRowCount(0);
        gradesTableModel.setRowCount(0);

        // Populate registered courses
        student.getRegisteredCourses().forEach(course ->
            registeredCoursesTableModel.addRow(new Object[]{course.getCourseCode(), course.getCourseName()})
        );

        // Populate grades
        student.getGrades().forEach(grade ->
            gradesTableModel.addRow(new Object[]{grade.getCourse().getCourseName(), grade.getGrade()})
        );
    }
}
