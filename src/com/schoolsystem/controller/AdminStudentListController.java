package com.schoolsystem.controller;

import com.schoolsystem.DataStore;
import com.schoolsystem.model.Student;
import com.schoolsystem.view.AdminStudentDetailPanel;
import com.schoolsystem.view.AdminStudentListPanel;
import com.schoolsystem.view.MainFrame;

import javax.swing.*;
import java.util.Optional;

public class AdminStudentListController {
    private AdminStudentListPanel adminStudentListPanel;
    private MainFrame mainFrame;

    public AdminStudentListController(AdminStudentListPanel adminStudentListPanel, MainFrame mainFrame) {
        this.adminStudentListPanel = adminStudentListPanel;
        this.mainFrame = mainFrame;
        initController();
    }

    private void initController() {
        adminStudentListPanel.getViewDetailsButton().addActionListener(e -> viewStudentDetails());
        adminStudentListPanel.getBackButton().addActionListener(e -> mainFrame.showPanel(MainFrame.ADMIN_DASHBOARD_PANEL));
    }

    private void viewStudentDetails() {
        String selectedUsername = adminStudentListPanel.getSelectedStudentUsername();
        if (selectedUsername != null) {
            Optional<Student> selectedStudent = DataStore.users.stream()
                    .filter(user -> user instanceof Student && user.getUsername().equals(selectedUsername))
                    .map(user -> (Student) user)
                    .findFirst();

            selectedStudent.ifPresent(student -> {
                AdminStudentDetailPanel adminStudentDetailPanel = new AdminStudentDetailPanel(mainFrame, student);
                new AdminStudentDetailController(adminStudentDetailPanel, mainFrame, student); // Create controller for the detail panel
                mainFrame.addPanel(adminStudentDetailPanel, MainFrame.ADMIN_STUDENT_DETAIL_PANEL);
                mainFrame.showPanel(MainFrame.ADMIN_STUDENT_DETAIL_PANEL);
            });
        } else {
            JOptionPane.showMessageDialog(adminStudentListPanel, "Please select a student to view details.");
        }
    }
}
