public class BasicTryCatch {
    public static void main(String[] args) {
        try {
            int divisor = 0;
            System.out.println(20 / divisor);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }
        System.out.println("Program continues.");
    }
}
