public class SpiralMatrix {

    public static void main(String[] args) {

        int[][] grid = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int top = 0, bottom = 2;
        int left = 0, right = 2;
        String separator = "";

        System.out.print("Spiral Order: [");

        while (top <= bottom && left <= right) {

            for (int j = left; j <= right; j++) {
                System.out.print(separator + grid[top][j]);
                separator = ", ";
            }
            top++;


            for (int i = top; i <= bottom; i++) {
                System.out.print(separator + grid[i][right]);
                separator = ", ";
            }
            right--;


            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    System.out.print(separator + grid[bottom][j]);
                    separator = ", ";
                }
                bottom--;
            }


            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(separator + grid[i][left]);
                    separator = ", ";
                }
                left++;
            }
        }

        System.out.println("]");
    }
}