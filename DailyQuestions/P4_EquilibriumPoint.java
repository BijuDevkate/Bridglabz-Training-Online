public class P4_EquilibriumPoint {
    public static void main(String[] args) {
        int[] weights = {1, 7, 3, 6, 5, 6};

        int total = 0;

        for (int weight : weights) {
            total += weight;
        }

        int leftSum = 0;
        boolean found = false;

        for (int i = 0; i < weights.length; i++) {
            int rightSum = total - leftSum - weights[i];

            if (leftSum == rightSum) {
                System.out.println("Balance Point: Slot " + (i + 1) +
                        " (Weight: " + weights[i] + ")");
                found = true;
                break;
            }

            leftSum += weights[i];
        }

        if (!found) {
            System.out.println("No Balance Point");
        }
    }
}