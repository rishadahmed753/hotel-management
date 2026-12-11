package exceptions;

/*
 * BookingException.java
 * Checked exception. We throw this when something goes wrong with
 * a booking, like cancelling a booking that is already cancelled,
 * or approving a booking that does not exist.
 * Because it is checked, the caller must handle it with try/catch
 * or write throws in the method.
 */
public class BookingException extends HotelException {

    private static final long serialVersionUID = 1L;

    public BookingException(String message) {
        super(message);
    }

    public BookingException(String message, Throwable cause) {
        super(message, cause);
    }
}
