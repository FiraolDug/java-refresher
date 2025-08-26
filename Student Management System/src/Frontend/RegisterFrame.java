package Frontend;

import Backend.User;
import Backend.UserDAO;
import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {
    public RegisterFrame() {
        setTitle("Student Management System - Register");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));
        getContentPane().setBackground(new Color(240, 240, 240));

        JTextField usernameField = new JTextField(10);
        JTextField fullNameField = new JTextField(10);
        JComboBox<String> roleCombo = new JComboBox<>(new String[]{"admin", "teacher", "student"});
        JPasswordField passwordField = new JPasswordField(10);

        add(new JLabel("Username:"));
        add(usernameField);
        add(new JLabel("Full Name:"));
        add(fullNameField);
        add(new JLabel("Role:"));
        add(roleCombo);
        add(new JLabel("Password:"));
        add(passwordField);

        JButton registerButton = new JButton("Register");
        registerButton.setFont(new Font("Arial", Font.BOLD, 12));
        registerButton.setBackground(new Color(100, 200, 100));
        registerButton.setForeground(Color.WHITE);
        registerButton.addActionListener(e -> {
            try {
                String username = usernameField.getText().trim();
                String fullName = fullNameField.getText().trim();
                String role = (String) roleCombo.getSelectedItem();
                String password = new String(passwordField.getPassword());
                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Username and password must be filled.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                User user = new User(0, username, fullName, role, password);
                UserDAO dao = new UserDAO();
                if (dao.addUser(user)) {
                    JOptionPane.showMessageDialog(this, "User registered successfully");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to register user", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        add(new JLabel());
        add(registerButton);

        setVisible(true);
    }
}