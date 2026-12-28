package ClassroomAssignment.Level2;
import java.util.Scanner;

public class StudentGradesTwoD {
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

        int subjectCount = 3;
        double maximumMarks = 100.0;

        double[][] marks = new double[studentCount][subjectCount];
        double[] percentages = new double[studentCount];
        String[] grades = new String[studentCount];

        String[] subjects = {"Physics", "Chemistry", "Maths"};

        for (int i = 0; i < marks.length; i++) {
            System.out.println("\nStudent " + (i + 1));

            for (int j = 0; j < marks[i].length; j++) {
                while (true) {
                    System.out.print("Enter " + subjects[j] + " marks: ");

                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid input. Try again.");
                        scanner.next();
                        continue;
                    }

                    double enteredMarks = scanner.nextDouble();

                    if (!Double.isFinite(enteredMarks)
                            || enteredMarks < 0
                            || enteredMarks > maximumMarks) {
                        System.out.println("Marks must be between 0 and 100.");
                        continue;
                    }

                    marks[i][j] = enteredMarks;
                    break;
                }
            }
        }

        for (int i = 0; i < marks.length; i++) {
            double totalMarks = 0.0;

            for (int j = 0; j < marks[i].length; j++) {
                totalMarks += marks[i][j];
            }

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

        for (int i = 0; i < marks.length; i++) {
            System.out.println("\nStudent " + (i + 1));

            for (int j = 0; j < marks[i].length; j++) {
                System.out.println(subjects[j] + ": " + marks[i][j]);
            }

            System.out.printf("Percentage: %.2f%%%n", percentages[i]);
            System.out.println("Grade: " + grades[i]);
        }

        scanner.close();
    }
}