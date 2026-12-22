public class BakeryReceiptCalculator {
    public static void main(String[] args) {
        int loaves = 3;
        int buns = 4;

        double breadPrice = 40;
        double bunPrice = 15;
        double bagFee = 5;

        double breadTotal = loaves * breadPrice;
        double bunTotal = buns * bunPrice;
        double total = breadTotal + bunTotal + bagFee;

        System.out.printf("Bread Loaves (%d x Rs 40.00): Rs %.2f%n",
                loaves, breadTotal);

        System.out.printf("Butter Buns (%d x Rs 15.00): Rs %.2f%n",
                buns, bunTotal);

        System.out.printf("Carry Bag Fee : Rs %.2f%n", bagFee);
        System.out.printf("Total Payable : Rs %.2f%n", total);
    }
}