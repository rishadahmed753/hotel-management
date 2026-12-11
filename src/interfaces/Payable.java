package interfaces;

import exceptions.PaymentException;

// Interface for anything that can process a payment
public interface Payable {

    // returns true if the payment went through
    boolean processPayment() throws PaymentException;
}
