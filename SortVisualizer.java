import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

public class SortVisualizer {
    public int[][] all;
    public int[] heights;
    public SortApp app; // ..

    public static int gridSize = 3;

    public static final int ITERATIONS = 100000;
    public static final boolean VISUAL = false;
    public static final int MAX_GRIDSIZE = 6;

    private HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();

    public SortVisualizer() {
        all = new int[gridSize][];
        heights = new int[gridSize];

        if (!VISUAL) {
            for (int i = 3; i <= MAX_GRIDSIZE; i++) {
                gridSize = i;
                System.out.println("TEST GRIDSIZE " + gridSize + " -----------------------------");
                manual();
                System.out.println("END TEST -------------------------------\n");
            }
        } else {
            visual();
        }
    }

    public void visual() {
        makeAll();

        app = new SortApp(all, heights);

        int last = 0;
        for (int i = 0; i < 5; i++) {
            sort(true);

            int curr = getValue();
            if (curr == last) {
                break;
            }

            last = curr;
        }
    }

    public void manual() {

        makeAll();

        ArrayList<Integer> errors = new ArrayList<>();
        ArrayList<Integer> values = new ArrayList<>();

        int fullMarks = 0;
        for (int test = 0; test < ITERATIONS; test++) {
            for (int i = 0; i < 5; i++) {
                sort(false);
            }

            int maxIterative = getValue();

            int maxRecursive = sortRecursive(new ArrayList<Integer>());
            errors.add(maxRecursive - maxIterative);
            values.add(maxRecursive);
            if (maxRecursive == maxIterative) {
                fullMarks++;
            }

            makeAll();
        }

        int total = 0;
        int maxIndex = 0;
        int max = errors.get(0);
        for (int i = 0; i < ITERATIONS; i++) {
            total += errors.get(i);
            if (max < errors.get(i)) {
                max = errors.get(i);
                maxIndex = i;
            }
        }

        int totalVal = 0;
        for (int i : values) {
            totalVal += i;
        }

        System.out.println("total error over " + ITERATIONS + " iterations: " + total);
        System.out.println("avg: " + ((double) total / ITERATIONS));

        System.out.println("average value: " + ((double) totalVal / ITERATIONS));
        System.out.println("Percent error: " + ((double) total / totalVal) * 100);

        System.out.println("max off: " + max);
        System.out.println("max error: " + ((double) max / values.get(maxIndex)) * 100);

        System.out.println("total perfect iterations: " + fullMarks);
        System.out.println("percentage of perfect: " + ((double)fullMarks / ITERATIONS) * 100);

        // System.out.println("Max iterative: " + maxIterative);
        // System.out.println("Path: " + Arrays.toString(heights));

        // System.out.println("Max recursive: " + maxRecursive);
        // System.out.println("Path: " + map.get(maxRecursive).toString());

    }

    private void makeAll() {
        all = new int[gridSize][];
        heights = new int[gridSize];

        for (int i = 0; i < gridSize; i++) {
            all[i] = new int[gridSize];
            for (int j = 0; j < gridSize; j++) {
                all[i][j] = fillValue();
            }
            heights[i] = i; // fill heights too
        }

        for (int[] arr : all) {
            Arrays.sort(arr);
        }
    }

    private int fillValue() {
        return (int) (Math.random() * 100); // 0-99
    }

    private int sortRecursive(ArrayList<Integer> chosen) {
        ArrayList<Integer> options = new ArrayList<>();

        if (chosen.size() == gridSize) {
            int sum = 0;
            for (int i = 0; i < gridSize; i++) {
                sum += all[chosen.get(i)][i];
            }

            map.put(sum, chosen);
            return sum;
        }

        for (int i = 0; i < gridSize; i++) {
            if (!chosen.contains(i)) {
                ArrayList<Integer> copy = new ArrayList<>(chosen);
                copy.add(i);
                options.add(sortRecursive(copy));
            }
        }

        return Collections.max(options);
    }

    private void sort(boolean visual) {
        for (int level = 0; level < gridSize; level++) {
            // delay !
            if (visual) {
                try {
                    TimeUnit.MILLISECONDS.sleep(100);
                } catch (InterruptedException e) {
                    System.out.println("shiii i broke it");
                }
            }

            ArrayList<Integer> lst = new ArrayList<>();
            for (int i : heights) {
                lst.add(i);
            }

            int currentPosition = lst.indexOf(level);
            for (int positionEnd = 0; positionEnd < gridSize; positionEnd++) {
                if (positionEnd == currentPosition) {
                    continue;
                }

                int compareLevel = heights[positionEnd];

                int compareVal = all[compareLevel][positionEnd] - all[compareLevel][currentPosition];
                int currentVal = all[level][positionEnd] - all[level][currentPosition];

                if (compareVal < currentVal) {
                    int tmp = heights[currentPosition];
                    heights[currentPosition] = heights[positionEnd];
                    heights[positionEnd] = tmp;

                    currentPosition = positionEnd;
                }
            }

            if (visual) {
                app.update(all);
            }
        }
    }

    private int getValue() {
        int maxIterative = 0;
        for (int i = 0; i < gridSize; i++) {
            maxIterative += all[heights[i]][i];
        }
        return maxIterative;
    }

    // 23 + 33 + 51 + 89 + 82 + 87
    // 23 + 57 + 51 + 58 + 90 + 87
}
