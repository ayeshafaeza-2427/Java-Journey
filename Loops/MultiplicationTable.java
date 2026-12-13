import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        System.out.print("Enter the limit: ");
        int limit = scanner.nextInt();

        if (limit <= 0) {
            System.out.println("Limit must be greater than zero.");
        } else {
            for (int i = 1; i <= limit; i++) {
                System.out.println(number + " x " + i + " = " + (number * i));
            }
        }

        scanner.close();
    }
}
