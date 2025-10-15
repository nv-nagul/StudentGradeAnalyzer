import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TablePanel extends JPanel {
    private final GradeManager manager;
    private final JTable table;
    private final DefaultTableModel model;

    public TablePanel(GradeManager manager) {
        this.manager = manager;
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new Object[]{"Name", "Score", "Grade"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void refreshTable() {
        model.setRowCount(0);
        for (Student s : manager.getStudents()) {
            model.addRow(new Object[]{s.name, s.score, s.getGrade()});
        }
    }
}
