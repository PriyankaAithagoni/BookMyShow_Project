package service;

import exception.*;
import model.*;
import util.*;

import java.util.List;

public class BookingService {

    public Booking bookTicket(Customer customer, Show show, int seatCount) throws SeatNotAvailableException {
        if (seatCount <= 0) throw new IllegalArgumentException("Seat count must be at least 1.");
        if (seatCount > show.getAvailableSeats()) throw new SeatNotAvailableException();

        show.bookSeats(seatCount);
        Booking booking = new Booking(IdGenerator.generateBookingId(), show, customer, seatCount);
        DataStore.bookings.add(booking);
        return booking;
    }

    public void cancelBooking(Customer customer, String bookingId) throws InvalidBookingException {
        Booking bookingToCancel = null;
        for (Booking b : DataStore.bookings) {
            if (b.getBookingId().equals(bookingId) && b.getCustomer().equals(customer)) {
                bookingToCancel = b;
                break;
            }
        }

        if (bookingToCancel == null) throw new InvalidBookingException();

        bookingToCancel.getShow().cancelSeats(bookingToCancel.getSeatCount());
        DataStore.bookings.remove(bookingToCancel);
    }
}
