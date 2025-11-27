package com.schoolsystem.controller;

import com.schoolsystem.DataStore;
import com.schoolsystem.model.User;
import com.schoolsystem.view.AdminDashboard;
import com.schoolsystem.view.LoginPage;
import com.schoolsystem.view.MainFrame; // Added this import
import com.schoolsystem.view.StudentDashboard;
import com.schoolsystem.view.SignupPage; // Added this import

import javax.swing.*;

public class AuthController {
    private LoginPage loginPage;
    private MainFrame mainFrame;

    public AuthController(LoginPage loginPage, MainFrame mainFrame) {
        this.loginPage = loginPage;
        this.mainFrame = mainFrame;
        initController();
    }

    private void initController() {
        loginPage.getLoginButton().addActionListener(e -> login());
        loginPage.getSignupButton().addActionListener(e -> mainFrame.showPanel(MainFrame.SIGNUP_PANEL));
    }

    private void login() {
        String username = loginPage.getUsername();
        String password = loginPage.getPassword();

        for (User user : DataStore.users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                // loginPage.dispose(); // No longer dispose of the frame
                if (user.getRole().equals("admin")) {
                    AdminDashboard adminDashboard = new AdminDashboard(mainFrame);
                    mainFrame.addPanel(adminDashboard, MainFrame.ADMIN_DASHBOARD_PANEL);
                    mainFrame.showPanel(MainFrame.ADMIN_DASHBOARD_PANEL);
                } else {
                    StudentDashboard studentDashboard = new StudentDashboard((com.schoolsystem.model.Student) user, mainFrame);
                    mainFrame.addPanel(studentDashboard, MainFrame.STUDENT_DASHBOARD_PANEL);
                    mainFrame.showPanel(MainFrame.STUDENT_DASHBOARD_PANEL);
                }
                return;
            }
        }
        JOptionPane.showMessageDialog(loginPage, "Invalid username or password");
    }


}
