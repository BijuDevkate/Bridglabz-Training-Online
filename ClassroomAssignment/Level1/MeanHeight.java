package ClassroomAssignment.Level1;

import java.util.Scanner;

public class MeanHeight {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Define the number of players and their height array.
        int playerCount = 11;
        double[] heights = new double[playerCount];

        // Initialize the sum of heights.
        double totalHeight = 0.0;

        // Take height input for every player.
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");

            // Validate the entered height.
            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a numeric height.");
                scanner.close();
                return;
            }

            double enteredHeight = scanner.nextDouble();

            // Reject non-positive or non-finite heights.
            if (!Double.isFinite(enteredHeight) || enteredHeight <= 0) {
                System.out.println("Invalid height. Height must be positive.");
                scanner.close();
                return;
            }

            heights[i] = enteredHeight;
        }

        // Calculate the sum of all player heights.
        for (int i = 0; i < heights.length; i++) {
            totalHeight += heights[i];
        }

        // Calculate and display the mean height.
        double meanHeight = totalHeight / heights.length;

        System.out.println("Mean height of the football team: " + meanHeight);

        scanner.close();
    }
}
