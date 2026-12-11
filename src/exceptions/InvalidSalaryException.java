package exceptions;

/*
 * InvalidSalaryException.java
 * Unchecked exception used by Staff.setSalary().
 * We throw it when the salary is zero or negative, because a staff
 * member cannot have that kind of salary.
 */
public class InvalidSalaryException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InvalidSalaryException(String message) {
        super(message);
    }
}
