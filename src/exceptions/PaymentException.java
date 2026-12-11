package exceptions;

/*
 * PaymentException.java
 * Checked exception for payment problems. For example when the amount
 * is zero or negative, when a payment is more than the bill, or when
 * the booking is confirmed before it is fully paid.
 */
public class PaymentException extends HotelException {

    private static final long serialVersionUID = 1L;

    public PaymentException(String message) {
        super(message);
    }

    public PaymentException(String message, Throwable cause) {
        super(message, cause);
    }
}
