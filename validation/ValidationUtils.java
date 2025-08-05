package validation;

public class ValidationUtils {

    // Check if the amount is valid (greater than 0)
    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }

    // Check if member ID is valid (non-empty)
    public static boolean isValidMemberId(String id) {
        return id != null && !id.trim().isEmpty();
    }

    // Check if a string is valid (non-empty)
    public static boolean isValidString(String input) {
        return input != null && !input.trim().isEmpty();
    }
}
