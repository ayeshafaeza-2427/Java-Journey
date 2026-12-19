public class TypeCasting {
    public static void main(String[] args) {
        int num = 10;

        double convertedNum = num;

        double value = 25.75;
        int convertedValue = (int) value;

        System.out.println("Widening (int to double): " + convertedNum);
        System.out.println("Narrowing (double to int): " + convertedValue);
    }
}
