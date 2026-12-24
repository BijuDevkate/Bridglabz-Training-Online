
import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter room type (S/D/U): ");
        char room = sc.next().charAt(0);

        System.out.print("Enter number of nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak season (true/false): ");
        boolean peak = sc.nextBoolean();

        System.out.print("Weekend (true/false): ");
        boolean weekend = sc.nextBoolean();

        System.out.print("Breakfast (true/false): ");
        boolean breakfast = sc.nextBoolean();

        double rate = 0;

        if (room == 'S') {
            rate = 2500;
        } else if (room == 'D') {
            rate = 4000;
        } else if (room == 'U') {
            rate = 7000;
        } else {
            System.out.println("Invalid room type");
            sc.close();
            return;
        }

        if (peak) {
            rate = rate + (rate * 25 / 100);
        }

        if (weekend) {
            rate += 500;
        }

        if (breakfast) {
            rate += 350;
        }

        double total = rate * nights;

        System.out.printf("Nightly Rate: Rs %.2f%n", rate);
        System.out.printf("Total Bill: Rs %.2f%n", total);

        sc.close();
    }
}
