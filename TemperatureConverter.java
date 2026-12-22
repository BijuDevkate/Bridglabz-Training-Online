public class TemperatureConverter {
    public static void main(String[] args) {
        double celsius = 38.0;

        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

        System.out.printf("Celsius : %.2f C%n", celsius);
        System.out.printf("Fahrenheit : %.2f F%n", fahrenheit);

        if (celsius >= 37.5) {
            System.out.println("Status : Fever Alert");
        } else {
            System.out.println("Status : Normal Reading");
        }
    }
}