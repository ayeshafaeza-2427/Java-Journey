public class BinarySearch {
    public static int search(int[] values, int target) {
        if (values == null) throw new IllegalArgumentException("Array must not be null");
        int left = 0;
        int right = values.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (values[mid] == target) return mid;
            if (values[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] values = {2, 4, 6, 8, 10};
        System.out.println("Found at index: " + search(values, 6));
        System.out.println("Missing target: " + search(values, 7));
        System.out.println("Empty array: " + search(new int[0], 3));
        System.out.println("First element: " + search(values, values[0]));
        System.out.println("Last element: " + search(values, values[values.length - 1]));
    }
}
