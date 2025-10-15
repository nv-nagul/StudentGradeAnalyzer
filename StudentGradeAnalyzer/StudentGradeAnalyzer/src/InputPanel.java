import javax.swing.*;
import java.awt.*;

public class InputPanel extends JPanel {
    public InputPanel(GradeManager manager, TablePanel tablePanel, ChartPanel chartPanel) {
        setLayout(new FlowLayout());

        JTextField nameField = new JTextField(10);
        JTextField scoreField = new JTextField(5);
        JButton addButton = new JButton("Add Student");

        add(new JLabel("Name:"));
        add(nameField);
        add(new JLabel("Score:"));
        add(scoreField);
        add(addButton);

        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int score = Integer.parseInt(scoreField.getText());

                if (score < 0 || score > 100) {
                    JOptionPane.showMessageDialog(this, "Score must be between 0 and 100.");
                    return;
                }

                manager.addStudent(new Student(name, score));
                tablePanel.refreshTable();
                chartPanel.repaint();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid number for score.");
            }
        });
    }
}