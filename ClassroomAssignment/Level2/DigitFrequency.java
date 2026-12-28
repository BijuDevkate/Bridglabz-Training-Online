package ClassroomAssignment.Level2;
import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");

        if (!scanner.hasNextLong()) {
            System.out.println("Invalid input.");
            scanner.close();
            return;
        }

        long number = scanner.nextLong();

        if (number < 0) {
            System.out.println("Number cannot be negative.");
            scanner.close();
            return;
        }

        long temp = number;
        int digitCount = 0;

        if (temp == 0) {
            digitCount = 1;
        }

        while (temp > 0) {
            digitCount++;
            temp /= 10;
        }

        int[] digits = new int[digitCount];
        int[] frequency = new int[10];

        temp = number;

        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (temp % 10);
            temp /= 10;
        }

        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        System.out.println("\nDigit Frequencies:");

        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println(i + " occurs " + frequency[i] + " time(s).");
            }
        }

        scanner.close();
    }
}