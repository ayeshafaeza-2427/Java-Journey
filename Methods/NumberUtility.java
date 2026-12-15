public class NumberUtility {
    public static int findGcd(int first, int second) {
        first = Math.abs(first);
        second = Math.abs(second);

        while (second != 0) {
            int remainder = first % second;
            first = second;
            second = remainder;
        }

        return first;
    }

    public static int findLcm(int first, int second) {
        if (first == 0 || second == 0) {
            return 0;
        }

        return Math.abs((first / findGcd(first, second)) * second);
    }

    public static void main(String[] args) {
        int first = 24;
        int second = 36;

        System.out.println("GCD: " + findGcd(first, second));
        System.out.println("LCM: " + findLcm(first, second));
    }
}