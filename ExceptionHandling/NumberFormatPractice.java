import java.util.Scanner;

public class NumberFormatPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        try {
            int number = Integer.parseInt(sc.nextLine());
            System.out.println("Number: " + number);
        } catch (NumberFormatException e) {
            System.out.println("Invalid integer.");
        }
        sc.close();
    }
}
