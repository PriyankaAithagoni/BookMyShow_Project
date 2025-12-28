package model;

public class Show {
    private String showId;
    private Movie movie;
    private Theatre theatre;
    private String showTime;
    private int totalSeats;
    private int availableSeats;

    public Show(String i, Movie movie, Theatre theatre, String showTime, int totalSeats) {
        this.showId = i;
        this.movie = movie;
        this.theatre = theatre;
        this.showTime = showTime;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    public String getShowId() { return showId; }
    public Movie getMovie() { return movie; }
    public Theatre getTheatre() { return theatre; }
    public String getShowTime() { return showTime; }
    public int getTotalSeats() { return totalSeats; }
    public int getAvailableSeats() { return availableSeats; }

    public void bookSeats(int count) { this.availableSeats -= count; }
    public void cancelSeats(int count) { this.availableSeats += count; }

    @Override
    public String toString() {
        return "Show ID: " + showId + ", Movie: " + movie.getTitle() + ", Theatre: " + theatre.getName() +
                ", Time: " + showTime + ", Available Seats: " + availableSeats;
    }
}
