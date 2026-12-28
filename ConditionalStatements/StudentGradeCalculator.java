import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;
        boolean validMarks = true;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter marks for subject " + i + ": ");
            if (!sc.hasNextInt()) {
                System.out.println("Please enter integer marks.");
                validMarks = false;
                break;
            }
            int marks = sc.nextInt();

            if (!isValid(marks)) {
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
                validMarks = false;
                break;
            }

            total += marks;
        }

        if (validMarks) {
            double average = total / 5.0;

            System.out.println("Total marks: " + total + "/500");
            System.out.printf("Average: %.2f%%%n", average);

            if (average >= 90) {
                System.out.println("Grade: A+");
            } else if (average >= 80) {
                System.out.println("Grade: A");
            } else if (average >= 70) {
                System.out.println("Grade: B");
            } else if (average >= 60) {
                System.out.println("Grade: C");
            } else if (average >= 40) {
                System.out.println("Grade: D");
            } else {
                System.out.println("Grade: F");
            }
        }

        sc.close();
    }

    private static boolean isValid(int marks) {
        return marks >= 0 && marks <= 100;
    }
}
