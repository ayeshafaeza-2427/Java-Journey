import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        if (!sc.hasNextDouble()) {
            System.out.println("Invalid first number.");
            sc.close();
            return;
        }
        double num1 = sc.nextDouble();

        System.out.print("Enter an operator (+, -, *, /, %): ");
        String operatorInput = sc.next();
        if (operatorInput.length() != 1) {
            System.out.println("Enter a single operator.");
            sc.close();
            return;
        }
        char operator = operatorInput.charAt(0);

        System.out.print("Enter second number: ");
        if (!sc.hasNextDouble()) {
            System.out.println("Invalid second number.");
            sc.close();
            return;
        }
        double num2 = sc.nextDouble();

        switch (operator) {
            case '+':
                System.out.println("Result: " + (num1 + num2));
                break;
            case '-':
                System.out.println("Result: " + (num1 - num2));
                break;
            case '*':
                System.out.println("Result: " + (num1 * num2));
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Cannot divide by zero");
                } else {
                    System.out.println("Result: " + (num1 / num2));
                }
                break;
            case '%':
                if (num2 == 0) {
                    System.out.println("Cannot calculate remainder with zero");
                } else {
                    System.out.println("Result: " + (num1 % num2));
                }
                break;
            default:
                System.out.println("Invalid operator. Choose +, -, *, /, or %.");
        }

        sc.close();
    }
}
