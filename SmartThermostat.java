
import java.util.Scanner;

public class SmartThermostat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter season (S/W): ");
        char season = sc.next().charAt(0);

        System.out.print("Enter room temperature: ");
        double temp = sc.nextDouble();

        String mode = "";
        int target = 0;

        if (season == 'S') {
            if (temp > 28) {
                mode = "High Cool";
                target = 22;
            } else if (temp >= 23) {
                mode = "Eco Cool";
                target = 24;
            } else {
                mode = "Fan Only";
                target = 26;
            }
        } else if (season == 'W') {
            if (temp < 16) {
                mode = "High Heat";
                target = 24;
            } else if (temp <= 22) {
                mode = "Eco Heat";
                target = 21;
            } else {
                mode = "Fan Only";
                target = 22;
            }
        } else {
            System.out.println("Invalid season");
            sc.close();
            return;
        }

        System.out.println("Active Mode: " + mode);
        System.out.println("Target Temperature: " + target + " C");

        sc.close();
    }
}
