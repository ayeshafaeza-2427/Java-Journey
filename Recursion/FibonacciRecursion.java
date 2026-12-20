import java.util.Scanner;

public class FibonacciRecursion {
    static long fibonacci(int position) {
        if (position <= 1) {
            return position;
        }
        return fibonacci(position - 1) + fibonacci(position - 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of terms (1-40): ");
        int terms = scanner.nextInt();

        if (terms < 1 || terms > 40) {
            System.out.println("Please enter a value between 1 and 40.");
            scanner.close();
            return;
        }

        for (int i = 0; i < terms; i++) {
            System.out.print(fibonacci(i));
            if (i < terms - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
        scanner.close();
    }
}