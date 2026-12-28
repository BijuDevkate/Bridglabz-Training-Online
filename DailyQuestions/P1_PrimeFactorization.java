import java.util.ArrayList;

public class P1_PrimeFactorization {
    public static void main(String[] args) {
        int n = 360;

        ArrayList<Integer> factors = new ArrayList<>();

        for (int i = 2; i <= Math.sqrt(n); i++) {
            while (n % i == 0) {
                factors.add(i);
                n = n / i;
            }
        }

        if (n > 1) {
            factors.add(n);
        }

        System.out.println("Prime Factors of 360: " + factors);
    }
}