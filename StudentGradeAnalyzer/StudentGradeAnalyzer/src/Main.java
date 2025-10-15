import javax.swing.*;
import java.awt.BorderLayout; // ✅ This line is essential!

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GradeManager manager = new GradeManager();
            TablePanel tablePanel = new TablePanel(manager);
            ChartPanel chartPanel = new ChartPanel(manager);
            InputPanel inputPanel = new InputPanel(manager, tablePanel, chartPanel);

            JFrame frame = new JFrame("Student Grade Analyzer");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 600);
            frame.setLayout(new BorderLayout());
            frame.add(inputPanel, BorderLayout.NORTH);
            frame.add(tablePanel, BorderLayout.CENTER);
            frame.add(chartPanel, BorderLayout.SOUTH);
            frame.setVisible(true);
        });
    }
}