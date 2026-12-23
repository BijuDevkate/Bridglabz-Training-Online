
import java.util.Scanner;
import java.util.Arrays;

public class ArrayLeftRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter rotation steps: ");
        int k = sc.nextInt();

        k = k % n;

        int temp[] = new int[n];

        for (int i = 0; i < n; i++) {
            temp[i] = arr[(i + k) % n];
        }

        System.out.println("Updated Shelf: " + Arrays.toString(temp));

        sc.close();
    }
}
