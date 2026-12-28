package ClassroomAssignment.Level1;

import java.util.Scanner;

public class NumberClassification {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Declare an array to store five integers.
        int numberCount = 5;
        int[] numbers = new int[numberCount];

        // Take input from the user.
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.close();
                return;
            }

            numbers[i] = scanner.nextInt();
        }

        // Classify each number as positive, negative, or zero.
        for (int i = 0; i < numbers.length; i++) {
            int currentNumber = numbers[i];

            if (currentNumber > 0) {
                System.out.print(currentNumber + " is positive and ");

                // Check whether a positive number is even or odd.
                if (currentNumber % 2 == 0) {
                    System.out.println("even.");
                } else {
                    System.out.println("odd.");
                }
            } else if (currentNumber < 0) {
                System.out.println(currentNumber + " is negative.");
            } else {
                System.out.println("The number is zero.");
            }
        }

        // Compare the first and last elements of the array.
        int firstNumber = numbers[0];
        int lastNumber = numbers[numbers.length - 1];

        if (firstNumber == lastNumber) {
            System.out.println("First and last elements are equal.");
        } else if (firstNumber > lastNumber) {
            System.out.println("First element is greater than the last element.");
        } else {
            System.out.println("First element is less than the last element.");
        }

        scanner.close();
    }
}