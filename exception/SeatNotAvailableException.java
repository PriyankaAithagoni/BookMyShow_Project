package exception;

public class SeatNotAvailableException extends Exception {
    public String getMessage() {
        return "Requested number of seats not available.";
    }
}
