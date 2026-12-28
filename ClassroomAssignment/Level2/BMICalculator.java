package ClassroomAssignment.Level2;
import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of persons: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input.");
            scanner.close();
            return;
        }

        int numberOfPersons = scanner.nextInt();

        if (numberOfPersons <= 0) {
            System.out.println("Number of persons must be positive.");
            scanner.close();
            return;
        }

        double[] weights = new double[numberOfPersons];
        double[] heights = new double[numberOfPersons];
        double[] bmiValues = new double[numberOfPersons];
        String[] weightStatuses = new String[numberOfPersons];

        for (int i = 0; i < numberOfPersons; i++) {
            System.out.print("Enter weight of person " + (i + 1) + " in kg: ");

            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid weight.");
                scanner.close();
                return;
            }

            weights[i] = scanner.nextDouble();

            if (!Double.isFinite(weights[i]) || weights[i] <= 0) {
                System.out.println("Weight must be positive.");
                scanner.close();
                return;
            }

            System.out.print("Enter height of person " + (i + 1) + " in meters: ");

            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid height.");
                scanner.close();
                return;
            }

            heights[i] = scanner.nextDouble();

            if (!Double.isFinite(heights[i]) || heights[i] <= 0) {
                System.out.println("Height must be positive.");
                scanner.close();
                return;
            }
        }

        for (int i = 0; i < numberOfPersons; i++) {
            bmiValues[i] = weights[i] / (heights[i] * heights[i]);

            if (bmiValues[i] < 18.5) {
                weightStatuses[i] = "Underweight";
            } else if (bmiValues[i] < 25.0) {
                weightStatuses[i] = "Normal";
            } else if (bmiValues[i] < 40.0) {
                weightStatuses[i] = "Overweight";
            } else {
                weightStatuses[i] = "Obese";
            }
        }

        System.out.println("\nBMI Report");

        for (int i = 0; i < numberOfPersons; i++) {
            System.out.println("\nPerson " + (i + 1));
            System.out.println("Weight: " + weights[i] + " kg");
            System.out.println("Height: " + heights[i] + " m");
            System.out.printf("BMI: %.2f%n", bmiValues[i]);
            System.out.println("Status: " + weightStatuses[i]);
        }

        scanner.close();
    }
}