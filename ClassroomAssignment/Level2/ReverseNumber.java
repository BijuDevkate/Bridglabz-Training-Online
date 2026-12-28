package ClassroomAssignment.Level2;
import java.util.Scanner;

public class ReverseNumber {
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

        temp = number;

        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (temp % 10);
            temp /= 10;
        }

        System.out.print("Reversed number: ");

        if (number == 0) {
            System.out.println(0);
        } else {
            boolean leadingZeros = true;

            for (int i = 0; i < digits.length; i++) {
                if (digits[i] != 0) {
                    leadingZeros = false;
                }

                if (!leadingZeros) {
                    System.out.print(digits[i]);
                }
            }

            System.out.println();
        }

        scanner.close();
    }
}