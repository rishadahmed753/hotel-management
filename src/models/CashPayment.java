package models;

import java.time.LocalDate;

import exceptions.PaymentException;
import utils.Validator;

// Payment with cash at the reception desk.
public class CashPayment extends Payment {

    public CashPayment(int paymentId, double amount, LocalDate date) throws PaymentException {
        super(paymentId, amount, date);
    }

    @Override
    public boolean processPayment() throws PaymentException {
        // cash must be more than 0
        if (!Validator.isValidAmount(getAmount())) {
            throw new PaymentException("Cash amount must be more than 0");
        }
        System.out.println("Cash payment of " + getAmount() + " received");
        return true;
    }
}
