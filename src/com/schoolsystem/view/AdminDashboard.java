package com.schoolsystem.view;

import com.schoolsystem.controller.AdminController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class AdminDashboard extends JPanel {
    private JButton manageStudentsButton; // Renamed for broader functionality
    private JButton logoutButton;
    private MainFrame mainFrame;

    public AdminDashboard(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Admin Dashboard", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 10, 10)); // Adjusted for 2 buttons
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        manageStudentsButton = new JButton("Manage Students"); // New button
        buttonPanel.add(manageStudentsButton);

        logoutButton = new JButton("Logout");
        buttonPanel.add(logoutButton);

        add(buttonPanel, BorderLayout.CENTER);

        new AdminController(this, mainFrame);
    }

    public JButton getManageStudentsButton() {
        return manageStudentsButton;
    }

    public JButton getLogoutButton() {
        return logoutButton;
    }
}
