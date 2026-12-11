package exceptions;

/*
 * RoomNotAvailableException.java
 * Checked exception. Thrown when a guest tries to book a room that
 * is already booked by someone else (available is false), or when
 * no room is given at all.
 */
public class RoomNotAvailableException extends HotelException {

    private static final long serialVersionUID = 1L;

    public RoomNotAvailableException(String message) {
        super(message);
    }

    public RoomNotAvailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
