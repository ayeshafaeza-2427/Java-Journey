public class FinallyPractice {
    public static void main(String[] args) {
        try {
            int divisor = 0;
            System.out.println(20 / divisor);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        } finally {
            System.out.println("Calculation finished.");
        }
    }
}
