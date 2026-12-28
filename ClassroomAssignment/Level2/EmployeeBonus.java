package ClassroomAssignment.Level2;

import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int employeeCount = 10;
        double[] salaries = new double[employeeCount];
        double[] yearsOfService = new double[employeeCount];
        double[] bonuses = new double[employeeCount];
        double[] newSalaries = new double[employeeCount];

        double bonusRateAboveFiveYears = 0.05;
        double bonusRateOtherwise = 0.02;

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        for (int i = 0; i < salaries.length; i++) {
            while (true) {
                System.out.print("Enter salary of employee " + (i + 1) + ": ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid salary. Try again.");
                    scanner.next();
                    continue;
                }

                double salary = scanner.nextDouble();

                if (!Double.isFinite(salary) || salary <= 0) {
                    System.out.println("Salary must be positive. Try again.");
                    continue;
                }

                salaries[i] = salary;
                break;
            }

            while (true) {
                System.out.print("Enter years of service of employee " + (i + 1) + ": ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input. Try again.");
                    scanner.next();
                    continue;
                }

                double service = scanner.nextDouble();

                if (!Double.isFinite(service) || service < 0) {
                    System.out.println("Years of service cannot be negative. Try again.");
                    continue;
                }

                yearsOfService[i] = service;
                break;
            }
        }

        for (int i = 0; i < salaries.length; i++) {
            double bonusRate = yearsOfService[i] > 5
                    ? bonusRateAboveFiveYears
                    : bonusRateOtherwise;

            bonuses[i] = salaries[i] * bonusRate;
            newSalaries[i] = salaries[i] + bonuses[i];

            totalBonus += bonuses[i];
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];

            System.out.println("\nEmployee " + (i + 1));
            System.out.println("Old Salary: " + salaries[i]);
            System.out.println("Bonus: " + bonuses[i]);
            System.out.println("New Salary: " + newSalaries[i]);
        }

        System.out.println("\nTotal Bonus Payout: " + totalBonus);
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total New Salary: " + totalNewSalary);

        scanner.close();
    }
}