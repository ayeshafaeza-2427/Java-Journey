import java.util.ArrayList;

public class ArrayListOperations {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.set(1, 25);
        numbers.remove(Integer.valueOf(10));
        System.out.println(numbers);
        System.out.println("Size: " + numbers.size());
    }
}
