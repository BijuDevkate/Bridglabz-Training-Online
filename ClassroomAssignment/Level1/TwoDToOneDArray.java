package ClassroomAssignment.Level1;

import java.util.Scanner;

public class TwoDToOneDArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take the number of rows from the user.
        System.out.print("Enter number of rows: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter an integer.");
            scanner.close();
            return;
        }

        int rows = scanner.nextInt();

        // Take the number of columns from the user.
        System.out.print("Enter number of columns: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter an integer.");
            scanner.close();
            return;
        }

        int columns = scanner.nextInt();

        // Validate matrix dimensions.
        if (rows <= 0 || columns <= 0) {
            System.out.println("Invalid dimensions. Rows and columns must be positive.");
            scanner.close();
            return;
        }

        // Create a 2D array to store matrix elements.
        int[][] matrix = new int[rows][columns];

        // Take input for every matrix element.
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print("Enter element [" + i + "][" + j + "]: ");

                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Please enter an integer.");
                    scanner.close();
                    return;
                }

                matrix[i][j] = scanner.nextInt();
            }
        }

        // Create a 1D array to store all matrix elements.
        int totalElements = rows * columns;
        int[] oneDimensionalArray = new int[totalElements];

        // Initialize the index for the 1D array.
        int index = 0;

        // Copy elements from the 2D array into the 1D array.
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                oneDimensionalArray[index] = matrix[i][j];
                index++;
            }
        }

        // Display the original 2D matrix.
        System.out.println("\nOriginal 2D Array:");

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Display the converted 1D array.
        System.out.println("\nConverted 1D Array:");

        for (int i = 0; i < oneDimensionalArray.length; i++) {
            System.out.print(oneDimensionalArray[i] + " ");
        }

        scanner.close();
    }
}
