public class P5_FirstRepeatingElement {
    public static void main(String[] args) {
        int[] numbers = {4, 7, 2, 7, 9, 2, 5};

        boolean found = false;

        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < i; j++) {
                if (numbers[i] == numbers[j]) {
                    System.out.println("First Repeat Found: " + numbers[i] +
                            " (at Position " + (i + 1) + ")");
                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("No Repeating Element Found");
        }
    }
}