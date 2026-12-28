package ClassroomAssignment.Level2;
import java.util.Scanner;

public class BMICalculatorTwoD {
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

        double[][] personData = new double[numberOfPersons][3];
        String[] weightStatuses = new String[numberOfPersons];

        for (int i = 0; i < personData.length; i++) {
            System.out.print("Enter weight of person " + (i + 1) + " in kg: ");

            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid weight.");
                scanner.close();
                return;
            }

            personData[i][0] = scanner.nextDouble();

            if (!Double.isFinite(personData[i][0]) || personData[i][0] <= 0) {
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

            personData[i][1] = scanner.nextDouble();

            if (!Double.isFinite(personData[i][1]) || personData[i][1] <= 0) {
                System.out.println("Height must be positive.");
                scanner.close();
                return;
            }
        }

        for (int i = 0; i < personData.length; i++) {
            double weight = personData[i][0];
            double height = personData[i][1];

            personData[i][2] = weight / (height * height);

            double bmi = personData[i][2];

            if (bmi < 18.5) {
                weightStatuses[i] = "Underweight";
            } else if (bmi < 25.0) {
                weightStatuses[i] = "Normal";
            } else if (bmi < 40.0) {
                weightStatuses[i] = "Overweight";
            } else {
                weightStatuses[i] = "Obese";
            }
        }

        System.out.println("\nBMI Report");

        for (int i = 0; i < personData.length; i++) {
            System.out.println("\nPerson " + (i + 1));
            System.out.println("Weight: " + personData[i][0] + " kg");
            System.out.println("Height: " + personData[i][1] + " m");
            System.out.printf("BMI: %.2f%n", personData[i][2]);
            System.out.println("Status: " + weightStatuses[i]);
        }

        scanner.close();
    }
}