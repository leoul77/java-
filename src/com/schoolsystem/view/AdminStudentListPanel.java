package com.schoolsystem.view;

import com.schoolsystem.DataStore;
import com.schoolsystem.model.Student;
import com.schoolsystem.model.User;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class AdminStudentListPanel extends JPanel {
    private MainFrame mainFrame;
    private JList<String> studentJList;
    private DefaultListModel<String> listModel;
    private JButton viewDetailsButton;
    private JButton backButton;

    public AdminStudentListPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Student List", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        studentJList = new JList<>(listModel);
        studentJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(studentJList);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        viewDetailsButton = new JButton("View Details");
        buttonPanel.add(viewDetailsButton);
        backButton = new JButton("Back to Admin Dashboard");
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);

        loadStudents();
    }

    private void loadStudents() {
        listModel.clear();
        List<Student> students = DataStore.users.stream()
                .filter(user -> user instanceof Student)
                .map(user -> (Student) user)
                .collect(Collectors.toList());
        for (Student student : students) {
            listModel.addElement(student.getUsername());
        }
    }

    public JButton getViewDetailsButton() {
        return viewDetailsButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public String getSelectedStudentUsername() {
        return studentJList.getSelectedValue();
    }
}
