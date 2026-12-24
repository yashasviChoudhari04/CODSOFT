import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Student Grade Calculator ===");
        int numSubjects = 0;

        while (true) {
            System.out.print("Enter the number of subjects: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                scanner.next();
                continue;
            }
            numSubjects = scanner.nextInt();
            if (numSubjects > 0) {
                break;
            }
            System.out.println("Number of subjects must be greater than 0!");
        }

        int totalMarks = 0;

        for (int i = 1; i <= numSubjects; i++) {
            int marks;
            while (true) {
                System.out.print("Enter marks for Subject " + i + " (0-100): ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid number!");
                    scanner.next();
                    continue;
                }
                marks = scanner.nextInt();
                if (marks >= 0 && marks <= 100) {
                    break;
                }
                System.out.println("Invalid marks! Enter between 0 and 100.");
            }
            totalMarks += marks;
        }

        double averagePercentage = (double) totalMarks / numSubjects;
        String grade;

        if (averagePercentage >= 90) {
            grade = "A+";
        } else if (averagePercentage >= 80) {
            grade = "A";
        } else if (averagePercentage >= 70) {
            grade = "B";
        } else if (averagePercentage >= 60) {
            grade = "C";
        } else if (averagePercentage >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("\n=== Result Summary ===");
        System.out.println("Total Marks: " + totalMarks + " / " + (numSubjects * 100));
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Grade: " + grade);

        scanner.close();
    }
}
