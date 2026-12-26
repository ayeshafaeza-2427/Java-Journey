import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static long calculateSum(int number) {
        if (number <= 0) {
            return 0;
        }

        return number + calculateSum(number - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int number = scanner.nextInt();

        if (number < 0) {
            System.out.println("Please enter a non-negative integer.");
        } else {
            System.out.println("Sum: " + calculateSum(number));
        }

        scanner.close();
    }
}