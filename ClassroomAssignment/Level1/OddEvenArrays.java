package ClassroomAssignment.Level1;

import java.util.Scanner;

public class OddEvenArrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take a positive integer from the user.
        System.out.print("Enter a natural number: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter an integer.");
            scanner.close();
            return;
        }

        int number = scanner.nextInt();

        // Validate that the number is natural.
        if (number < 1) {
            System.out.println("Invalid input. Enter a positive integer.");
            scanner.close();
            return;
        }

        // Allocate arrays large enough to hold either type of number.
        int arraySize = number / 2 + 1;
        int[] oddNumbers = new int[arraySize];
        int[] evenNumbers = new int[arraySize];

        // Initialize indexes for both arrays.
        int oddIndex = 0;
        int evenIndex = 0;

        // Separate odd and even numbers from 1 to the given number.
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                evenNumbers[evenIndex] = i;
                evenIndex++;
            } else {
                oddNumbers[oddIndex] = i;
                oddIndex++;
            }
        }

        // Display all odd numbers using the valid array index.
        System.out.println("Odd numbers:");

        for (int i = 0; i < oddIndex; i++) {
            System.out.print(oddNumbers[i] + " ");
        }

        // Display all even numbers using the valid array index.
        System.out.println("\nEven numbers:");

        for (int i = 0; i < evenIndex; i++) {
            System.out.print(evenNumbers[i] + " ");
        }

        scanner.close();
    }
}
