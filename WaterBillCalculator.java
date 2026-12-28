public class WaterBillCalculator {
    public static void main(String[] args) {
        int usage = 65;

        double charge = 0;
        double rebate = 0;
        double levy = 0;

        if (usage <= 20) {
            charge = usage * 15;
        } else if (usage <= 50) {
            charge = (20 * 15) + ((usage - 20) * 28);
        } else {
            charge = (20 * 15) + (30 * 28) + ((usage - 50) * 42);
        }

        if (usage < 15) {
            rebate = 100;
        }

        if (usage > 60) {
            levy = charge * 0.12;
        }

        double total = charge - rebate + levy;

        System.out.printf("Usage Charge: Rs %.2f%n", charge);
        System.out.printf("Levy (12%%): Rs %.2f%n", levy);
        System.out.printf("Total: Rs %.2f%n", total);
    }
}