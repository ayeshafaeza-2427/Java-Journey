public class ArrayIndexPractice {
    public static void main(String[] args) {
        int[] marks = {78, 85, 91};
        try {
            System.out.println(marks[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index is outside the array.");
        }
    }
}
