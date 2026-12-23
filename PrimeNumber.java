
import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start: ");
        int start = sc.nextInt();

        System.out.print("Enter end: ");
        int end = sc.nextInt();

        int count = 0;

        System.out.print("Prime numbers: ");

        for (int n = start; n <= end; n++) {
            int flag = 0;

            if (n < 2)
                continue;

            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    flag = 1;
                    break;
                }
            }

            if (flag == 0) {
                System.out.print(n + " ");
                count++;
            }
        }

        System.out.println("\nCount: " + count);

        sc.close();
    }
}
