public class EggCartonCalculator {
    public static void main(String[] args) {
        int eggs = 149;

        int trays = eggs / 12;
        int leftover = eggs % 12;

        System.out.println("Total Eggs : " + eggs);
        System.out.println("Full Trays(12): " + trays);
        System.out.println("Leftover Eggs : " + leftover);
    }
}