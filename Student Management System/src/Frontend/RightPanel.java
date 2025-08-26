package Frontend;

import Backend.Student;
import Backend.StudentManager;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RightPanel extends JPanel {
    JTable table;
    DefaultTableModel model;
    StudentManager studentManager;

    public RightPanel(StudentManager studentManager) {
        this.studentManager = studentManager;
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));

        model = new DefaultTableModel(new String[]{"ID", "Name", "Grade", "Section"}, 0);
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setGridColor(new Color(200, 200, 200));
        table.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        refreshTable();
    }

    public void refreshTable() {
        model.setRowCount(0);
        for (Student s : studentManager.getAllStudents()) {
            model.addRow(new Object[]{
                    s.getId(),
                    s.getName(),
                    s.getGrade(),
                    s.getSection()
            });
        }
    }
}