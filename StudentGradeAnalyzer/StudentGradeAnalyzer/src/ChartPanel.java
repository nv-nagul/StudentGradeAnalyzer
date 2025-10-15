import javax.swing.*;
import java.awt.*;

public class ChartPanel extends JPanel {
    private final GradeManager manager;

    public ChartPanel(GradeManager manager) {
        this.manager = manager;
        setPreferredSize(new Dimension(400, 300));
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int[] counts = manager.getGradeCounts();
        String[] labels = {"A", "B", "C", "D", "F"};
        int x = 50;

        for (int i = 0; i < counts.length; i++) {
            g.setColor(Color.BLUE);
            g.fillRect(x, 250 - counts[i] * 20, 40, counts[i] * 20);
            g.setColor(Color.BLACK);
            g.drawRect(x, 250 - counts[i] * 20, 40, counts[i] * 20);
            g.drawString(labels[i], x + 15, 270);
            x += 60;
        }
    }
}