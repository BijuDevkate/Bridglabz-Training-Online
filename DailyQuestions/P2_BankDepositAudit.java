public class P2_BankDepositAudit {
    public static void main(String[] args) {
        int[] deposits = {500, 0, 1200, 99999, 300};

        int total = 0;

        for (int amount : deposits) {
            if (amount == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }

            if (amount == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }

            System.out.println("Counted slip: Rs " + amount);
            total += amount;
        }

        System.out.println("Audited Valid Total: Rs " + total);
    }
}