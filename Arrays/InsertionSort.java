import java.util.Arrays;

public class InsertionSort {
    public static void sort(int[] values) {
        if (values == null) throw new IllegalArgumentException("Array must not be null");
        for (int i = 1; i < values.length; i++) {
            int key = values[i];
            int j = i - 1;
            while (j >= 0 && values[j] > key) {
                values[j + 1] = values[j];
                j--;
            }
            values[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] values = {5, 2, 4, 1, 3};
        sort(values);
        System.out.println("Sorted: " + Arrays.toString(values));
        int[] duplicates = {3, -1, 3, 0};
        sort(duplicates);
        System.out.println("Duplicates and negatives: " + Arrays.toString(duplicates));
        int[] empty = {};
        sort(empty);
        System.out.println("Empty array: " + Arrays.toString(empty));
        int[] descending = {5, 4, 3, 2, 1};
        sort(descending);
        System.out.println("Reverse order input: " + Arrays.toString(descending));
    }
}
