public class CustomException extends Exception {
    public CustomException(String message) {
        super(message);
    }

    static void checkMarks(int marks) throws CustomException {
        if (marks < 0 || marks > 100) {
            throw new CustomException("Marks must be between 0 and 100.");
        }
        System.out.println("Valid marks.");
    }

    public static void main(String[] args) {
        try {
            checkMarks(105);
        } catch (CustomException e) {
            System.out.println(e.getMessage());
        }
    }
}
