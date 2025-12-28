package exception;

public class InvalidLoginException extends Exception {
    public String getMessage() {
        return "Invalid username or password.";
    }
}
