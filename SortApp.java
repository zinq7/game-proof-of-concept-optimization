import javax.swing.*;

import java.awt.*;

public class SortApp extends JFrame {
    private int[][] all;
    private int[] heights;

    private final int WIDTH = 50 * SortVisualizer.gridSize;
    private final int HEIGHT = 50 * SortVisualizer.gridSize;

    private JPanel contents;
    private JTextPane[][] contentPanes;

    public SortApp(int[][] all, int[] heights) {
        super();
        this.all = all;
        this.heights = heights;

        this.setSize(WIDTH, HEIGHT);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        contents = new JPanel(new GridLayout(SortVisualizer.gridSize, SortVisualizer.gridSize));

        contentPanes = new JTextPane[SortVisualizer.gridSize][];
        for (int y = 0; y < SortVisualizer.gridSize; y++) {
            contentPanes[y] = new JTextPane[SortVisualizer.gridSize];
            for (int x = 0; x < SortVisualizer.gridSize; x++) {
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
        for (int y = 0; y < SortVisualizer.gridSize; y++) {
            for (int x = 0; x < SortVisualizer.gridSize; x++) {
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
