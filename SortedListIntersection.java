import java.util.Arrays;

public class SortedListIntersection {
    public static void main(String[] args) {
        int[] shelfA = {10, 20, 20, 30, 50};
        int[] shelfB = {20, 30, 30, 40, 50};

        int i = 0;
        int j = 0;

        int[] result = new int[Math.min(shelfA.length, shelfB.length)];
        int k = 0;

        while (i < shelfA.length && j < shelfB.length) {
            if (shelfA[i] == shelfB[j]) {
                if (k == 0 || result[k - 1] != shelfA[i]) {
                    result[k++] = shelfA[i];
                }
                i++;
                j++;
            } else if (shelfA[i] < shelfB[j]) {
                i++;
            } else {
                j++;
            }
        }

        int[] uniqueCodes = Arrays.copyOf(result, k);

        System.out.println("Unique Shared Codes: " + Arrays.toString(uniqueCodes));
    }
}