package exceptions;

/*
 * HotelException.java
 * This is the base exception for our whole hotel project.
 * All the checked exceptions (Booking, Payment, RoomNotAvailable)
 * extend this class, so in Main we can catch all of them together
 * by just writing catch (HotelException e).
 *
 * Note: the unchecked ones (InvalidName, InvalidPhone etc.) extend
 * RuntimeException because Java does not allow one class to be both
 * checked and unchecked. They still follow the same naming style.
 */
public class HotelException extends Exception {

    private static final long serialVersionUID = 1L;

    // simple constructor, only takes the error message
    public HotelException(String message) {
        super(message);
    }

    // second constructor, used when we want to keep the original cause too
    public HotelException(String message, Throwable cause) {
        super(message, cause);
    }
}
