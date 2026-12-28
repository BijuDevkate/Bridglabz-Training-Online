package ClassroomAssignment.Level1;

import java.util.Scanner;

public class FizzBuzz {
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
        if (number < 1) {
            System.out.println("Invalid input. Enter a positive integer.");
            scanner.close();
            return;
        }

        // Define the divisors used in the FizzBuzz logic.
        int fizzDivisor = 3;
        int buzzDivisor = 5;

        // Create an array to store the FizzBuzz results.
        String[] results = new String[number];

        // Generate FizzBuzz results from 1 to the given number.
        for (int i = 1; i <= results.length; i++) {

            // Check divisibility by both 3 and 5 first.
            if (i % fizzDivisor == 0 && i % buzzDivisor == 0) {
                results[i - 1] = "FizzBuzz";
            } else if (i % fizzDivisor == 0) {
                results[i - 1] = "Fizz";
            } else if (i % buzzDivisor == 0) {
                results[i - 1] = "Buzz";
            } else {
                results[i - 1] = String.valueOf(i);
            }
        }

        // Display the results with their positions.
        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + (i + 1) + " = " + results[i]);
        }

        scanner.close();
    }
}
