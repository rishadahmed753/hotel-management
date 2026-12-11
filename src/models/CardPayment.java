package models;

import java.time.LocalDate;

import exceptions.InvalidCardException;
import exceptions.PaymentException;
import utils.Validator;

// Payment with a debit or credit card.
public class CardPayment extends Payment {

    private String cardNumber;

    @SuppressWarnings("this-escape")
    public CardPayment(int paymentId, double amount, LocalDate date, String cardNumber)
            throws PaymentException {
        super(paymentId, amount, date);
        setCardNumber(cardNumber);
    }

    /** Returns a masked card number; the complete number is never exposed. */
    public String getCardNumber() {
        if (cardNumber == null || cardNumber.length() < 4) {
            return "****";
        }
        return "************" + cardNumber.substring(cardNumber.length() - 4);
    }

    public void setCardNumber(String cardNumber) throws InvalidCardException {
        if (isRegistered()) {
            throw new IllegalStateException("Registered card payment details cannot be changed");
        }
        Validator.validateCardNumber(cardNumber);
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean processPayment() throws PaymentException {
        // card number is already checked in the setter, but we check again
        if (cardNumber == null) {
            throw new PaymentException("Card number is missing");
        }
        // show only the last 4 digits
        String last4 = cardNumber.substring(cardNumber.length() - 4);
        System.out.println("Card payment of " + getAmount() + " done with card ending " + last4);
        return true;
    }
}
