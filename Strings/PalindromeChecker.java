import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word or phrase: ");
        String input = scanner.nextLine();

        String normalized = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase(java.util.Locale.ROOT);
        String reversed = new StringBuilder(normalized).reverse().toString();

        System.out.println("Normalized text: " + normalized);
        if (normalized.isEmpty()) {
            System.out.println("Enter at least one letter or digit.");
        } else if (normalized.equals(reversed)) {
            System.out.println("It is a palindrome.");
        } else {
            System.out.println("It is not a palindrome.");
        }

        scanner.close();
    }
}