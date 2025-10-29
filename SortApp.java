import javax.swing.*;
import javax.swing.GroupLayout.Alignment;

import java.awt.*;

public class SortApp extends JFrame {
    private int[][] all;
    private int[] heights;

    private final int WIDTH = 50 * SortVisualizer.GRID_SIZE;
    private final int HEIGHT = 50 * SortVisualizer.GRID_SIZE;

    private JPanel contents;
    private JTextPane[][] contentPanes;

    public SortApp(int[][] all, int[] heights) {
        super();
        this.all = all;
        this.heights = heights;

        this.setSize(WIDTH, HEIGHT);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        contents = new JPanel(new GridLayout(SortVisualizer.GRID_SIZE, SortVisualizer.GRID_SIZE));

        contentPanes = new JTextPane[SortVisualizer.GRID_SIZE][];
        for (int y = 0; y < SortVisualizer.GRID_SIZE; y++) {
            contentPanes[y] = new JTextPane[SortVisualizer.GRID_SIZE];
            for (int x = 0; x < SortVisualizer.GRID_SIZE; x++) {
                contentPanes[y][x] = new JTextPane();
                contentPanes[y][x].setText(all[y][x] + "");

                contentPanes[y][x].setFont(contentPanes[y][x].getFont().deriveFont(24f));
                // contentPanes[y][x].setAlignmentX(JTextPane.CENTER_ALIGNMENT);
                // contentPanes[y][x].setAlignmentY(JTextPane.CENTER_ALIGNMENT);

                contents.add(contentPanes[y][x]);
            }
        }

        this.add(contents);
        this.setVisible(true);

        updateApp();
    }

    public void update(int[][] newAll) {
        this.all = newAll;
        updateApp();
    }

    private void updateApp() {
        // ... update the app
        for (int y = 0; y < SortVisualizer.GRID_SIZE; y++) {
            for (int x = 0; x < SortVisualizer.GRID_SIZE; x++) {
                if (!contentPanes[y][x].getText().equals(all[y][x] + "")) {
                    contentPanes[y][x].setText(all[y][x] + "");
                    contentPanes[y][x].setBackground(Color.GREEN); // green if changed
                } else {
                    contentPanes[y][x].setBackground(Color.WHITE);
                }
            }
        }

        for (int i = 0; i < heights.length; i++) {
            contentPanes[heights[i]][i].setBackground(Color.BLUE);
        }
    }
}
