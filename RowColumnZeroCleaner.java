import java.util.Arrays;

public class RowColumnZeroCleaner {

    public static void main(String[] args) {
        int[][] grid = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };

        boolean[] zeroRow = new boolean[grid.length];
        boolean[] zeroCol = new boolean[grid[0].length];


        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 0) {
                    zeroRow[i] = true;
                    zeroCol[j] = true;
                }
            }
        }


        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (zeroRow[i] || zeroCol[j]) {
                    grid[i][j] = 0;
                }
            }
        }

        for (int[] row : grid) {
            System.out.println(Arrays.toString(row));
        }
    }
}