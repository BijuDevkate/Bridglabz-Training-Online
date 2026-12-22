public class FreightCargoCalculator {
    public static void main(String[] args) {
        char zone = 'E';
        double weight = 60;
        boolean hazardous = true;
        boolean priority = true;

        double rate = 0;

        switch (zone) {
            case 'N': rate = 12; break;
            case 'S': rate = 15; break;
            case 'E': rate = 18; break;
            case 'W': rate = 14; break;
            default:
                System.out.println("Invalid Zone");
                return;
        }

        double base = weight * rate;
        double heavyFee = weight > 50 ? base * 0.10 : 0;
        double hazardFee = hazardous ? 500 : 0;

        double total = base + heavyFee + hazardFee;

        if (priority) {
            total *= 1.25;
        }

        System.out.printf("Zone Base Charge : Rs %.2f%n", base);
        System.out.printf("Heavy Fee (10%%) : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total : Rs %.2f%n", total);
    }
}