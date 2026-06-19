package iut.sae.algo.sobriete.etu92;

public class TasDeSable {

    public static int[][] effondrer(int[][] bac) {
        if (bac == null || bac.length == 0 || bac[0].length == 0) {
            return new int[0][0];
        }

        int rows = bac.length;
        int cols = bac[0].length;

        // Work on a copy to avoid modifying original
        int[][] grid = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(bac[i], 0, grid[i], 0, cols);
        }

        int[] di = {-1, 0, 1, 0};  // North, East, South, West
        int[] dj = {0, 1, 0, -1};
        int[][] dir = new int[rows][cols]; // direction index per cell (0-3)

        boolean changed;
        do {
            changed = false;

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    while (grid[i][j] >= 2) {
                        int d = dir[i][j];
                        int ni = i + di[d];
                        int nj = j + dj[d];

                        boolean moved = false;

                        if (ni >= 0 && ni < rows && nj >= 0 && nj < cols) {
                            if (grid[ni][nj] < grid[i][j] - 1) {  // strict condition for stability
                                grid[ni][nj]++;
                                grid[i][j]--;
                                changed = true;
                                moved = true;
                            }
                        }

                        // Cycle direction
                        dir[i][j] = (d + 1) % 4;

                        // If we did a full cycle without moving, stop for this cell
                        if (!moved && dir[i][j] == 0) {
                            break;
                        }
                    }
                }
            }
        } while (changed);

        return grid;
    }
}
