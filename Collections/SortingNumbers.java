import java.util.ArrayList;
import java.util.Collections;

public class SortingNumbers {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(42);
        numbers.add(7);
        numbers.add(19);
        numbers.add(3);
        Collections.sort(numbers);
        System.out.println("Ascending: " + numbers);
        Collections.reverse(numbers);
        System.out.println("Descending: " + numbers);
    }
}
