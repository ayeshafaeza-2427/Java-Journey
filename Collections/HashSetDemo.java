import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<Integer> numbers = new HashSet<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(10);
        System.out.println(numbers);
        System.out.println("Unique count: " + numbers.size());
        System.out.println("Contains 20: " + numbers.contains(20));
    }
}
