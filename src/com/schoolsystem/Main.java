package com.schoolsystem;

import com.schoolsystem.controller.AuthController;
import com.schoolsystem.controller.SignupController;
import com.schoolsystem.view.LoginPage;
import com.schoolsystem.view.MainFrame;
import com.schoolsystem.view.SignupPage;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();

            LoginPage loginPage = new LoginPage(mainFrame);
            new AuthController(loginPage, mainFrame);
            mainFrame.addPanel(loginPage, MainFrame.LOGIN_PANEL);

            SignupPage signupPage = new SignupPage(mainFrame);
            new SignupController(signupPage, mainFrame);
            mainFrame.addPanel(signupPage, MainFrame.SIGNUP_PANEL);

            mainFrame.showPanel(MainFrame.LOGIN_PANEL);
            mainFrame.setVisible(true);
        });
    }
}
