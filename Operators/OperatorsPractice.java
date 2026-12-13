public class OperatorsPractice {
    public static void main(String[] args) {
        int a = 20;
        int b = 6;

        System.out.println("=== Arithmetic Operators ===");
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Integer Division: " + (a / b));
        System.out.println("Floating-point Division: " + ((double) a / b));
        System.out.println("Modulus: " + (a % b));

        System.out.println("\n=== Relational Operators ===");
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));

        System.out.println("\n=== Logical Operators ===");
        System.out.println("AND: " + (a > 10 && b < 10));
        System.out.println("OR: " + (a < 10 || b < 10));
        System.out.println("NOT: " + !(a > b));

        System.out.println("\n=== Assignment Operators ===");
        int x = 10;
        x += 5;
        System.out.println("After += 5: " + x);
        x -= 3;
        System.out.println("After -= 3: " + x);
        x *= 2;
        System.out.println("After *= 2: " + x);
        x /= 4;
        System.out.println("After /= 4: " + x);
        x %= 3;
        System.out.println("After %= 3: " + x);

        System.out.println("\n=== Increment and Decrement ===");
        int num = 5;
        System.out.println("Original: " + num);
        System.out.println("Pre-increment: " + (++num));
        System.out.println("Post-increment: " + (num++));
        System.out.println("After post-increment: " + num);
        System.out.println("Pre-decrement: " + (--num));
        System.out.println("Post-decrement: " + (num--));
        System.out.println("Final value: " + num);

        System.out.println("\n=== Bitwise Operators ===");
        int first = 5;
        int second = 3;
        System.out.println("first & second: " + (first & second));
        System.out.println("first | second: " + (first | second));
        System.out.println("first ^ second: " + (first ^ second));
        System.out.println("first << 1: " + (first << 1));
        System.out.println("first >> 1: " + (first >> 1));

        System.out.println("\n=== Ternary Operator ===");
        int age = 20;
        String status = age >= 18 ? "Adult" : "Minor";
        System.out.println("Age " + age + ": " + status);
    }
}
