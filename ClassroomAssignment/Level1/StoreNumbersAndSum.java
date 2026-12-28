package ClassroomAssignment.Level1;


import java.util.Scanner;

public class StoreNumbersAndSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Define the maximum array size and initialize variables.
        int maxSize = 10;
        double[] numbers = new double[maxSize];
        int index = 0;
        double total = 0.0;

        // Keep accepting numbers until a stopping condition is met.
        while (true) {
            // Stop if the array is full.
            if (index == numbers.length) {
                System.out.println("Maximum capacity reached.");
                break;
            }

            System.out.print("Enter a positive number (0 or negative to stop): ");

            // Validate decimal or integer input.
            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.close();
                return;
            }

            double enteredNumber = scanner.nextDouble();

            // Stop when the user enters zero or a negative number.
            if (enteredNumber <= 0) {
                break;
            }

            // Store the valid number and increment the index.
            numbers[index] = enteredNumber;
            index++;
        }

        // Display stored numbers and calculate their sum.
        System.out.println("\nStored numbers:");

        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total += numbers[i];
        }

        // Display the final sum.
        System.out.println("Total sum: " + total);

        scanner.close();
    }
}