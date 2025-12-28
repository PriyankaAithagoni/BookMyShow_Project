package util;

public class ValidationUtil {

    public static boolean isEmpty(String value) {
        return value == null || value.trim().length() == 0;
    }

    public static boolean isValidUsername(String username) {
        return username.length() >= 3;
    }

    public static boolean isValidPassword(String password) {
        return password.length() >= 6;
    }
}
