import java.util.Scanner;

public class LargestOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int comparison = Integer.compare(a, b);

        if (comparison > 0) {
            System.out.println(a + " is larger");
        } else if (comparison < 0) {
            System.out.println(b + " is larger");
        } else {
            System.out.println("Both numbers are equal");
        }

        sc.close();
    }
}
