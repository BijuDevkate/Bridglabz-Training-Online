package ClassroomAssignment.Level2;
import java.util.Scanner;

public class StudentGrades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input.");
            scanner.close();
            return;
        }

        int studentCount = scanner.nextInt();

        if (studentCount <= 0) {
            System.out.println("Number of students must be positive.");
            scanner.close();
            return;
        }

        double[] physicsMarks = new double[studentCount];
        double[] chemistryMarks = new double[studentCount];
        double[] mathsMarks = new double[studentCount];
        double[] percentages = new double[studentCount];
        String[] grades = new String[studentCount];

        double maximumMarksPerSubject = 100.0;
        int subjectCount = 3;

        for (int i = 0; i < studentCount; i++) {
            System.out.println("\nStudent " + (i + 1));

            while (true) {
                System.out.print("Enter Physics marks: ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input. Try again.");
                    scanner.next();
                    continue;
                }

                double marks = scanner.nextDouble();

                if (!Double.isFinite(marks) || marks < 0 || marks > maximumMarksPerSubject) {
                    System.out.println("Marks must be between 0 and 100.");
                    continue;
                }

                physicsMarks[i] = marks;
                break;
            }

            while (true) {
                System.out.print("Enter Chemistry marks: ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input. Try again.");
                    scanner.next();
                    continue;
                }

                double marks = scanner.nextDouble();

                if (!Double.isFinite(marks) || marks < 0 || marks > maximumMarksPerSubject) {
                    System.out.println("Marks must be between 0 and 100.");
                    continue;
                }

                chemistryMarks[i] = marks;
                break;
            }

            while (true) {
                System.out.print("Enter Maths marks: ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input. Try again.");
                    scanner.next();
                    continue;
                }

                double marks = scanner.nextDouble();

                if (!Double.isFinite(marks) || marks < 0 || marks > maximumMarksPerSubject) {
                    System.out.println("Marks must be between 0 and 100.");
                    continue;
                }

                mathsMarks[i] = marks;
                break;
            }
        }

        for (int i = 0; i < studentCount; i++) {
            double totalMarks = physicsMarks[i] + chemistryMarks[i] + mathsMarks[i];

            percentages[i] = totalMarks / subjectCount;

            if (percentages[i] >= 80) {
                grades[i] = "A";
            } else if (percentages[i] >= 70) {
                grades[i] = "B";
            } else if (percentages[i] >= 60) {
                grades[i] = "C";
            } else if (percentages[i] >= 50) {
                grades[i] = "D";
            } else if (percentages[i] >= 40) {
                grades[i] = "E";
            } else {
                grades[i] = "R";
            }
        }

        System.out.println("\nStudent Results");

        for (int i = 0; i < studentCount; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.println("Physics: " + physicsMarks[i]);
            System.out.println("Chemistry: " + chemistryMarks[i]);
            System.out.println("Maths: " + mathsMarks[i]);
            System.out.printf("Percentage: %.2f%%%n", percentages[i]);
            System.out.println("Grade: " + grades[i]);
        }

        scanner.close();
    }
}