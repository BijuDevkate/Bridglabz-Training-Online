package ClassroomAssignment.Level1;

import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Declare the number of students and their age array.
        int studentCount = 10;
        int[] ages = new int[studentCount];

        // Take age input for every student.
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");

            // Validate integer input.
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.close();
                return;
            }

            ages[i] = scanner.nextInt();
        }

        // Check voting eligibility for each student.
        int votingAge = 18;

        for (int i = 0; i < ages.length; i++) {
            int age = ages[i];

            if (age < 0) {
                System.out.println("Invalid age: " + age);
            } else if (age >= votingAge) {
                System.out.println("The student with age " + age + " can vote.");
            } else {
                System.out.println("The student with age " + age + " cannot vote.");
            }
        }

        scanner.close();
    }
}