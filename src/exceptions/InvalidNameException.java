package exceptions;

/*
 * InvalidNameException.java
 * Unchecked exception (extends RuntimeException), so we do not have
 * to write try/catch every time we call setName().
 * Thrown when a name is empty, null, or has numbers in it.
 */
public class InvalidNameException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InvalidNameException(String message) {
        super(message);
    }
}
