package exceptions;

/*
 * InvalidCardException.java
 * Unchecked exception for a bad card number.
 * CardPayment.setCardNumber() throws this when the number is empty
 * or is not exactly 16 digits.
 */
public class InvalidCardException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InvalidCardException(String message) {
        super(message);
    }
}
