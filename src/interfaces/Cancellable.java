package interfaces;

import exceptions.BookingException;

// Interface for things that can be cancelled (Booking, Guest, Manager)
public interface Cancellable {

    // cancels the booking, throws if it cannot be cancelled
    void cancelBooking() throws BookingException;
}
