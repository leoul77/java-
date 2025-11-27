package com.schoolsystem.view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;

    public static final String LOGIN_PANEL = "Login";
    public static final String SIGNUP_PANEL = "Signup";
    public static final String ADMIN_DASHBOARD_PANEL = "AdminDashboard";
    public static final String STUDENT_DASHBOARD_PANEL = "StudentDashboard";
    public static final String ADMIN_STUDENT_LIST_PANEL = "AdminStudentList";
    public static final String ADMIN_STUDENT_DETAIL_PANEL = "AdminStudentDetail";
    public static final String STUDENT_REGISTER_COURSE_PANEL = "StudentRegisterCourse";
    public static final String STUDENT_VIEW_GRADES_PANEL = "StudentViewGrades";


    public MainFrame() {
        setTitle("School Management System");
        setSize(800, 600); // Make it bigger
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        add(mainPanel);
    }

    public void addPanel(JPanel panel, String name) {
        mainPanel.add(panel, name);
    }

    public void showPanel(String name) {
        cardLayout.show(mainPanel, name);
    }
}
