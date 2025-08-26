package Frontend;

import Backend.StudentManager;
import Backend.User;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public MainFrame(User user) {
        setTitle("Student Management System - " + user.getRole());
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        StudentManager studentManager = new StudentManager();
        RightPanel rightPanel = new RightPanel(studentManager);
        LeftPanel leftPanel = new LeftPanel(studentManager, rightPanel, user);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setDividerLocation(300);

        // Add Register User button for admins
        if (user.getRole().equals("admin")) {
            JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            topPanel.setBackground(new Color(200, 200, 200));
            JButton registerButton = new JButton("Register User");
            registerButton.setFont(new Font("Arial", Font.BOLD, 12));
            registerButton.setBackground(new Color(100, 200, 100));
            registerButton.setForeground(Color.WHITE);
            registerButton.addActionListener(e -> new RegisterFrame());
            topPanel.add(registerButton);
            add(topPanel, BorderLayout.NORTH);
        }

        add(splitPane, BorderLayout.CENTER);
        setVisible(true);
    }
}