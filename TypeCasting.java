public class TypeCasting {
    public static void main(String[] args) {
        int num = 10;

        double convertedNum = num;

        double value = 25.75;
        int convertedValue = (int) value;

        int negativeValue = (int) -12.9;

        System.out.println("Widening (int to double): " + convertedNum);
        System.out.println("Narrowing (double to int): " + convertedValue);
        System.out.println("Negative narrowing: " + negativeValue);
    }
}
