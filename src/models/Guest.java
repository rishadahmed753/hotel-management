package models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import exceptions.BookingException;
import exceptions.InvalidDateException;
import exceptions.RoomNotAvailableException;
import interfaces.Cancellable;
import utils.Validator;

// A hotel guest. A guest can book rooms and cancel them.
// A guest can hold up to 10 active (not cancelled) bookings at the same time.
public class Guest extends User implements Cancellable {

    private static final int MAX_BOOKINGS = 10;

    private String idNumber;
    private final List<Booking> bookings = new ArrayList<>();
    private int bookingSequence = 0; // how many bookings this guest made, used for the id

    @SuppressWarnings("this-escape")
    public Guest(int userId, String name, String phone, String idNumber) {
        super(userId, name, phone);
        setIdNumber(idNumber);
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    // version 1: no room given, so we only check if the guest can still book
    public void bookRoom() throws RoomNotAvailableException {
        if (getActiveBookingCount() >= MAX_BOOKINGS) {
            throw new RoomNotAvailableException("Guest already has " + MAX_BOOKINGS + " active bookings");
        }
        System.out.println("Please choose a room and dates to book.");
    }

    // version 2: book a real room for the given dates.
    // The room must be free for the whole date range (see Room.isAvailable(from, to)).
    public void bookRoom(Room room, LocalDate from, LocalDate to)
            throws RoomNotAvailableException, InvalidDateException {
        // check dates first
        Validator.validateDates(from, to);

        if (room == null) {
            throw new RoomNotAvailableException("This room is not available");
        }
        if (getActiveBookingCount() >= MAX_BOOKINGS) {
            throw new RoomNotAvailableException("Guest already has " + MAX_BOOKINGS + " active bookings");
        }

        // booking id is made from user id and booking number (user 1, first booking = 101)
        // if that id is already used by somebody else, we take the next number
        int number = bookingSequence + 1;
        while (Booking.isBookingIdUsed(getUserId() * 100 + number)) {
            number++;
        }
        int bookingId = getUserId() * 100 + number;

        // the Booking checks the room, the dates and the id, and throws if something is wrong
        Booking booking;
        try {
            booking = new Booking(bookingId, this, room, from, to);
        } catch (BookingException e) {
            // the UML says bookRoom throws only the room/date exceptions, so we convert it
            throw new RoomNotAvailableException(e.getMessage(), e);
        }

        bookingSequence = number;
        addBooking(booking);
        System.out.println("Room booked successfully. Booking id: " + bookingId);
    }

    // cancels the latest booking that is not cancelled yet
    @Override
    public void cancelBooking() throws BookingException {
        for (int i = bookings.size() - 1; i >= 0; i--) {
            if (bookings.get(i).isActive()) {
                bookings.get(i).cancelBooking();
                return;
            }
        }
        throw new BookingException("No active booking to cancel");
    }

    // small helper to keep a booking in the list (only own bookings, no duplicates)
    public void addBooking(Booking booking) {
        if (booking == null || booking.getGuest() != this || bookings.contains(booking)) {
            return;
        }
        bookings.add(booking);
    }

    public Booking[] getBookings() {
        return bookings.toArray(new Booking[0]);
    }

    // all bookings, also the cancelled ones
    public int getBookingCount() {
        return bookings.size();
    }

    // only the bookings that are not cancelled
    public int getActiveBookingCount() {
        int count = 0;
        for (Booking b : bookings) {
            if (b.isActive()) {
                count++;
            }
        }
        return count;
    }

    @Override
    public String getRole() {
        return "Guest";
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("ID Number : " + idNumber);
        System.out.println("Bookings  : " + getBookingCount());
    }
}
