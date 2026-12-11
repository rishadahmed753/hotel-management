package exceptions;

/*
 * InvalidPriceException.java
 * Unchecked exception used by Room.setPrice().
 * A room price cannot be zero or negative, so we throw this
 * when someone tries to set a wrong price.
 */
public class InvalidPriceException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InvalidPriceException(String message) {
        super(message);
    }
}
