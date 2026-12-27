import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = {12, 7, 25, 3, 18, 9};

        System.out.print("Enter the number to search: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Enter a valid integer.");
            scanner.close();
            return;
        }
        int target = scanner.nextInt();
        int position = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                position = i;
                break;
            }
        }

        scanner.close();

        if (position == -1) {
            System.out.println(target + " was not found.");
        } else {
            System.out.println(target + " found at index " + position + " (position " + (position + 1) + ").");
        }
    }
}