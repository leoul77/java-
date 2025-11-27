package com.schoolsystem.controller;

import com.schoolsystem.DataStore;
import com.schoolsystem.model.Course;
import com.schoolsystem.model.Grade;
import com.schoolsystem.model.Student;
import com.schoolsystem.model.User;
import com.schoolsystem.view.AdminDashboard;
import com.schoolsystem.view.AdminStudentListPanel;
import com.schoolsystem.view.MainFrame;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AdminController {
    private AdminDashboard adminDashboard;
    private MainFrame mainFrame;

    public AdminController(AdminDashboard adminDashboard, MainFrame mainFrame) {
        this.adminDashboard = adminDashboard;
        this.mainFrame = mainFrame;
        initController();
    }

    private void initController() {
        adminDashboard.getManageStudentsButton().addActionListener(e -> {
            AdminStudentListPanel adminStudentListPanel = new AdminStudentListPanel(mainFrame);
            new AdminStudentListController(adminStudentListPanel, mainFrame); // Create controller for the list panel
            mainFrame.addPanel(adminStudentListPanel, MainFrame.ADMIN_STUDENT_LIST_PANEL);
            mainFrame.showPanel(MainFrame.ADMIN_STUDENT_LIST_PANEL);
        });
        adminDashboard.getLogoutButton().addActionListener(e -> mainFrame.showPanel(MainFrame.LOGIN_PANEL));
    }
}
