package ClassroomAssignment.Level1;

import java.util.Scanner;
import java.util.Arrays;

public class NumberFactors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take a positive integer from the user.
        System.out.print("Enter a positive integer: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter an integer.");
            scanner.close();
            return;
        }

        int number = scanner.nextInt();

        // Validate the entered number.
        if (number <= 0) {
            System.out.println("Invalid input. Number must be positive.");
            scanner.close();
            return;
        }

        // Initialize the factors array and its index.
        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        // Find all factors of the given number.
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {

                // Increase array capacity when it becomes full.
                if (index == factors.length) {
                    int newSize = factors.length * 2;

                    // Copy existing elements into a larger array.
                    factors = Arrays.copyOf(factors, newSize);
                }

                // Store the factor and increment the index.
                factors[index] = i;
                index++;
            }
        }

        // Display the factors stored in the array.
        System.out.println("Factors of " + number + ":");

        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }

        scanner.close();
    }
}
