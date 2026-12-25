public class MultipleCatchExample {
    public static void main(String[] args) {
        String[] values = {"12", "abc"};
        try {
            int index = args.length > 0 ? Integer.parseInt(args[0]) : 1;
            System.out.println(Integer.parseInt(values[index]));
        } catch (NumberFormatException e) {
            System.out.println("Enter a valid integer.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index is outside the array.");
        }
    }
}
