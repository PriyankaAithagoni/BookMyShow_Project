package util;

public class IdGenerator {
    private static int userId = 1;
    private static int movieId = 1;
    private static int theatreId = 2;
    private static int showId = 3;
    private static int bookingId = 5;

    public static String generateUserId() { return "U"+userId++; }
    public static String generateMovieId() { return "M"+movieId++; }
    public static String generateTheatreId() { return "T"+theatreId++; }
    public static String generateShowId() { return "S"+showId++; }
    public static String generateBookingId() { return "B"+bookingId++; }
}
