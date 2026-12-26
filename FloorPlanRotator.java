import java.util.Arrays;

public class FloorPlanRotator {

    static void rotateClockwise(int[][] grid) {
        int n = grid.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }

        for (int i = 0; i < n; i++) {
            for (int left = 0, right = n - 1; left < right; left++, right--) {
                int temp = grid[i][left];
                grid[i][left] = grid[i][right];
                grid[i][right] = temp;
            }
        }
    }

    public static void main(String[] args) {
        int[][] grid = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        rotateClockwise(grid);

        System.out.println("Rotated 90 Clockwise:");
        for (int[] row : grid) {
            System.out.println(Arrays.toString(row));
        }
    }
}