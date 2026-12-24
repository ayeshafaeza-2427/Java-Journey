public class FinallyExample {
    public static void main(String[] args) {
        try {
            int result = 15 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Division failed.");
        } finally {
            System.out.println("Calculation finished.");
        }
    }
}
