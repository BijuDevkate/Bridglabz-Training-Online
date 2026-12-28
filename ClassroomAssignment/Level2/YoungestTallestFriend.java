package ClassroomAssignment.Level2;
import java.util.Scanner;

public class YoungestTallestFriend {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter age of " + names[i] + ": ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid age.");
                scanner.close();
                return;
            }

            ages[i] = scanner.nextInt();

            if (ages[i] <= 0) {
                System.out.println("Age must be positive.");
                scanner.close();
                return;
            }

            System.out.print("Enter height of " + names[i] + " in cm: ");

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

        int youngestIndex = 0;
        int tallestIndex = 0;

        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }

            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        System.out.println("\nYoungest Friend: " + names[youngestIndex]);
        System.out.println("Age: " + ages[youngestIndex]);

        System.out.println("\nTallest Friend: " + names[tallestIndex]);
        System.out.println("Height: " + heights[tallestIndex] + " cm");

        scanner.close();
    }
}