package exceptions;

/*
 * InvalidDateException.java
 * Unchecked exception for wrong dates in a booking.
 * Used in setCheckInDate() and setCheckOutDate() when the date is
 * null, is in the past, or when check-out comes before check-in.
 */
public class InvalidDateException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InvalidDateException(String message) {
        super(message);
    }
}
