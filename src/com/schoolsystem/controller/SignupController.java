package com.schoolsystem.controller;

import com.schoolsystem.DataStore;
import com.schoolsystem.model.Student;
import com.schoolsystem.model.Admin; // Added this import
import com.schoolsystem.view.MainFrame;
import com.schoolsystem.view.SignupPage;

import javax.swing.*;

public class SignupController {
    private SignupPage signupPage;
    private MainFrame mainFrame; // Added MainFrame reference

    public SignupController(SignupPage signupPage, MainFrame mainFrame) { // Updated constructor
        this.signupPage = signupPage;
        this.mainFrame = mainFrame;
        initController();
    }

    private void initController() {
        signupPage.getSignupButton().addActionListener(e -> signup());
        signupPage.getBackToLoginButton().addActionListener(e -> mainFrame.showPanel(MainFrame.LOGIN_PANEL));
    }

    private void signup() {
        String username = signupPage.getUsername();
        String password = signupPage.getPassword();
        String role = signupPage.getRole();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(signupPage, "Username and password cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (com.schoolsystem.model.User existingUser : DataStore.users) {
            if (existingUser.getUsername().equals(username)) {
                JOptionPane.showMessageDialog(signupPage, "Username already exists.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        if ("student".equals(role)) {
            DataStore.users.add(new Student(username, password));
            JOptionPane.showMessageDialog(signupPage, "Signup successful! You can now login.");
            mainFrame.showPanel(MainFrame.LOGIN_PANEL); // Navigate back to login
        } else if ("admin".equals(role)) {
            DataStore.users.add(new Admin(username, password));
            JOptionPane.showMessageDialog(signupPage, "Admin signup successful! You can now login.");
            mainFrame.showPanel(MainFrame.LOGIN_PANEL); // Navigate back to login
        } else {
            JOptionPane.showMessageDialog(signupPage, "Invalid role selected.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
