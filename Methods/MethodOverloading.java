public class MethodOverloading {
    static int add(int first, int second) {
        return first + second;
    }

    static double add(double first, double second) {
        return first + second;
    }

    static int add(int first, int second, int third) {
        return first + second + third;
    }

    public static void main(String[] args) {
        System.out.println("Sum of two integers: " + add(10, 20));
        System.out.println("Sum of two decimals: " + add(4.5, 3.2));
        System.out.println("Sum of three integers: " + add(5, 10, 15));
    }
}
