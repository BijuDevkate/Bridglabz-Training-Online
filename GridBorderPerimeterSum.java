public class GridBorderPerimeterSum {
    public static void main(String[] args) {
        int[][] grid = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };

        int borderSum = 0;
        int interiorSum = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {

                if (i == 0 || i == grid.length - 1 ||
                        j == 0 || j == grid[i].length - 1) {
                    borderSum += grid[i][j];
                } else {
                    interiorSum += grid[i][j];
                }
            }
        }

        System.out.println("Outer Border Sum: " + borderSum);
        System.out.println("Interior Sum: " + interiorSum);
    }
}