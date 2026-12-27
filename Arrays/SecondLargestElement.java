import java.util.Scanner;

public class SecondLargestElement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter array size: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Enter a valid integer for the array size.");
            scanner.close();
            return;
        }
        int size = scanner.nextInt();

        if (size < 2) {
            System.out.println("Enter at least two elements.");
            scanner.close();
            return;
        }

        int[] numbers = new int[size];
        System.out.println("Enter " + size + " integers (duplicates are allowed):");
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        Integer largest = null;
        Integer secondLargest = null;

        for (int number : numbers) {
            if (largest == null || number > largest) {
                if (largest != null) {
                    secondLargest = largest;
                }
                largest = number;
            } else if (number != largest && (secondLargest == null || number > secondLargest)) {
                secondLargest = number;
            }
        }

        if (secondLargest == null) {
            System.out.println("No distinct second largest element exists.");
        } else {
            System.out.println("Second largest element: " + secondLargest);
        }
        scanner.close();
    }
}