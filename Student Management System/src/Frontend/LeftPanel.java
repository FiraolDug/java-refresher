package Frontend;

import Backend.Student;
import Backend.StudentManager;
import Backend.User;
import javax.swing.*;
import java.awt.*;

public class LeftPanel extends JPanel {
    JTextField idField, nameField, gradeField, sectionField;
    JButton addBtn, clearBtn, updateBtn, deleteBtn;
    RightPanel rightPanel;
    StudentManager studentManager;
    User currentUser;

    public LeftPanel(StudentManager studentManager, RightPanel rightPanel, User currentUser) {
        this.studentManager = studentManager;
        this.rightPanel = rightPanel;
        this.currentUser = currentUser;

        setLayout(new GridLayout(7, 2, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(230, 230, 230));

        add(new JLabel("ID:"));
        idField = new JTextField();
        add(idField);

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Grade:"));
        gradeField = new JTextField();
        add(gradeField);

        add(new JLabel("Section:"));
        sectionField = new JTextField();
        add(sectionField);

        addBtn = new JButton("Add");
        clearBtn = new JButton("Clear");
        updateBtn = new JButton("Update");
        deleteBtn = new JButton("Delete");

        addBtn.setBackground(new Color(100, 150, 255));
        addBtn.setForeground(Color.WHITE);
        clearBtn.setBackground(new Color(150, 150, 150));
        clearBtn.setForeground(Color.WHITE);
        updateBtn.setBackground(new Color(100, 200, 100));
        updateBtn.setForeground(Color.WHITE);
        deleteBtn.setBackground(new Color(255, 100, 100));
        deleteBtn.setForeground(Color.WHITE);

        // Role-based restrictions
        if (!currentUser.getRole().equals("admin")) {
            addBtn.setEnabled(false);
            deleteBtn.setEnabled(false);
        }
        if (currentUser.getRole().equals("student")) {
            updateBtn.setEnabled(false);
            idField.setEditable(false);
            nameField.setEditable(false);
            gradeField.setEditable(false);
            sectionField.setEditable(false);
            loadStudentDetails();
        }

        add(addBtn);
        add(clearBtn);
        add(updateBtn);
        add(deleteBtn);

        // ADD
        addBtn.addActionListener(e -> {
            try {
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                if (id.isEmpty() || name.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "ID and Name are required.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Student student = new Student(
                        id,
                        name,
                        Float.parseFloat(gradeField.getText()),
                        Integer.parseInt(sectionField.getText())
                );
                if (studentManager.addStudent(student)) {
                    JOptionPane.showMessageDialog(this, "Student added!");
                    rightPanel.refreshTable();
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add student.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // UPDATE
        updateBtn.addActionListener(e -> {
            int row = rightPanel.table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a student to update.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                if (id.isEmpty() || name.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "ID and Name are required.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Student updated = new Student(
                        id,
                        name,
                        Float.parseFloat(gradeField.getText()),
                        Integer.parseInt(sectionField.getText())
                );
                if (studentManager.updateStudent(id, updated)) {
                    JOptionPane.showMessageDialog(this, "Student updated!");
                    rightPanel.refreshTable();
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update student.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // DELETE
        deleteBtn.addActionListener(e -> {
            int row = rightPanel.table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a student to delete.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String id = (String) rightPanel.model.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Delete student " + id + "?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (studentManager.deleteStudent(id)) {
                    JOptionPane.showMessageDialog(this, "Student deleted!");
                    rightPanel.refreshTable();
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete student.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // CLEAR
        clearBtn.addActionListener(e -> clearFields());

        // Auto-fill when row is selected
        rightPanel.table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = rightPanel.table.getSelectedRow();
                if (row != -1) {
                    idField.setText(rightPanel.model.getValueAt(row, 0).toString());
                    nameField.setText(rightPanel.model.getValueAt(row, 1).toString());
                    gradeField.setText(rightPanel.model.getValueAt(row, 2).toString());
                    sectionField.setText(rightPanel.model.getValueAt(row, 3).toString());
                }
            }
        });
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        gradeField.setText("");
        sectionField.setText("");
        rightPanel.table.clearSelection();
    }

    private void loadStudentDetails() {
        Student student = studentManager.searchStudent(currentUser.getUserName());
        if (student != null) {
            idField.setText(student.getId());
            nameField.setText(student.getName());
            gradeField.setText(String.valueOf(student.getGrade()));
            sectionField.setText(String.valueOf(student.getSection()));
        }
    }
}