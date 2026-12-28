package ClassroomAssignment.Level1;

import java.util.Scanner;

public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take an integer input from the user.
        System.out.print("Enter a number: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter an integer.");
            scanner.close();
            return;
        }

        int number = scanner.nextInt();

        // Define the multiplication range.
        int startMultiplier = 6;
        int endMultiplier = 9;
        int tableSize = endMultiplier - startMultiplier + 1;

        // Create an array to store the results.
        int[] multiplicationResults = new int[tableSize];

        // Calculate and store the multiplication results.
        for (int i = 0; i < multiplicationResults.length; i++) {
            int multiplier = startMultiplier + i;
            multiplicationResults[i] = number * multiplier;
        }

        // Display the multiplication results.
        for (int i = 0; i < multiplicationResults.length; i++) {
            int multiplier = startMultiplier + i;

            System.out.println(number + " * " + multiplier
                    + " = " + multiplicationResults[i]);
        }

        scanner.close();
    }
}
