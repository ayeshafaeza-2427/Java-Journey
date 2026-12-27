import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Enter a valid integer for the array size.");
            scanner.close();
            return;
        }
        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("Array size must be positive.");
            scanner.close();
            return;
        }

        int[] numbers = new int[size];
        long sum = 0;

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
            sum += numbers[i];
        }

        System.out.println("Sum of array elements: " + sum);
        System.out.println("Average: " + (double) sum / size);
        scanner.close();
    }
}
