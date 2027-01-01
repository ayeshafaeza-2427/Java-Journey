public class AgeValidation {
    static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be at least 18.");
        }
    }

    public static void main(String[] args) {
        try {
            validateAge(16);
            System.out.println("Age accepted.");
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}
