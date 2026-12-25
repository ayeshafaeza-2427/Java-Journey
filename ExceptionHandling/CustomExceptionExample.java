public class CustomExceptionExample {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String message) {
            super(message);
        }
    }

    static void validateAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Age cannot be negative.");
        }
    }

    public static void main(String[] args) {
        try {
            validateAge(-1);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}
