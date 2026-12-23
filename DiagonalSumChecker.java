
import java.util.Scanner;

public class DiagonalSumChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[][] = new int[3][3];

        System.out.println("Enter 3x3 matrix:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int primary = 0;
        int secondary = 0;

        for (int i = 0; i < 3; i++) {
            primary += arr[i][i];
            secondary += arr[i][2 - i];
        }

        System.out.println("Primary Diagonal: " + primary);
        System.out.println("Secondary Diagonal: " + secondary);

        sc.close();
    }
}
