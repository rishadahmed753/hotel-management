package models;

import exceptions.InvalidPriceException;
import exceptions.RoomNotAvailableException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import utils.Validator;

// Room class. It stores the room number, type, price per night
// and the list of bookings of this room.
//
// Availability works in two levels:
//   1. "available" flag  = the room is in service (false means closed, for example
//                          under repair, so nobody can book it at all).
//   2. date check        = isAvailable(from, to) looks at the bookings of the room and
//                          says if the room is free for that date range.
// A cancelled booking never blocks a room.
public class Room {

    private int roomNo;
    private String roomType;
    private double price;
    private boolean available;           // true = room is in service
    private final List<Booking> bookings = new ArrayList<>();

    // constructor takes all fields
    @SuppressWarnings("this-escape")
    public Room(int roomNo, String roomType, double price, boolean available) {
        setRoomNo(roomNo);
        setRoomType(roomType);
        setPrice(price); // this one checks the price
        setAvailable(available);
    }

    public int getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(int roomNo) {
        this.roomNo = roomNo;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public double getPrice() {
        return price;
    }

    // price must be valid, Validator throws InvalidPriceException if not
    public void setPrice(double price) throws InvalidPriceException {
        Validator.validatePrice(price);
        this.price = price;
    }

    // true if the room is in service (not closed). For dates use isAvailable(from, to).
    public boolean isAvailable() {
        return available;
    }

    // false = close the room (no new booking), true = open it again
    public void setAvailable(boolean available) {
        this.available = available;
    }

    // version 2 (overloading): is the room free for the date range [from, to)?
    // Check-out day is free, so another guest can check in on that day.
    public boolean isAvailable(LocalDate from, LocalDate to) {
        return isAvailable(from, to, null);
    }

    // version 3: same check but one booking is ignored (used when a booking changes its dates)
    public boolean isAvailable(LocalDate from, LocalDate to, Booking ignore) {
        if (!available || from == null || to == null || !to.isAfter(from)) {
            return false;
        }
        for (Booking b : bookings) {
            if (b != ignore && b.isActive() && b.overlaps(from, to)) {
                return false;
            }
        }
        return true;
    }

    // Only Booking calls this (package-private), so a booking cannot skip the checks.
    void addBooking(Booking booking) throws RoomNotAvailableException {
        if (booking == null || bookings.contains(booking)) {
            return;
        }
        if (!isAvailable(booking.getCheckInDate(), booking.getCheckOutDate(), booking)) {
            throw new RoomNotAvailableException("Room " + roomNo + " is not available from "
                    + booking.getCheckInDate() + " to " + booking.getCheckOutDate());
        }
        bookings.add(booking);
    }

    // all bookings of this room (also the cancelled ones), read only
    public List<Booking> getBookings() {
        return Collections.unmodifiableList(bookings);
    }
}
