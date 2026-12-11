package exceptions;

/*
 * InvalidPhoneException.java
 * Unchecked exception for a wrong phone number.
 * Thrown from setPhone() when the number is empty, has letters,
 * or is not 11 digits long (like our Bangladeshi numbers).
 */
public class InvalidPhoneException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InvalidPhoneException(String message) {
        super(message);
    }
}
