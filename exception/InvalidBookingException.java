package exception;

public class InvalidBookingException extends Exception{
	 public String getMessage() {
	        return "Booking not found or not owned by user.";
	    }
}
