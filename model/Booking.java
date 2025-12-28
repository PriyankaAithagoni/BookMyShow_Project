package model;

public class Booking {
    private String bookingId;
    private Show show;
    private Customer customer;
    private int seatCount;

    public Booking(String bookingId, Show show, Customer customer, int seatCount) {
        this.bookingId = bookingId;
        this.show = show;
        this.customer = customer;
        this.seatCount = seatCount;
    }

    public String getBookingId() { return bookingId; }
    public Show getShow() { return show; }
    public Customer getCustomer() { return customer; }
    public int getSeatCount() { return seatCount; }
}
