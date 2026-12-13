import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks for subject 1: ");
        int mark1 = sc.nextInt();
        System.out.print("Enter marks for subject 2: ");
        int mark2 = sc.nextInt();
        System.out.print("Enter marks for subject 3: ");
        int mark3 = sc.nextInt();
        System.out.print("Enter marks for subject 4: ");
        int mark4 = sc.nextInt();
        System.out.print("Enter marks for subject 5: ");
        int mark5 = sc.nextInt();

        if (!isValid(mark1) || !isValid(mark2) || !isValid(mark3)
                || !isValid(mark4) || !isValid(mark5)) {
            System.out.println("Invalid marks. Enter values between 0 and 100.");
        } else {
            int total = mark1 + mark2 + mark3 + mark4 + mark5;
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
