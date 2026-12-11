package models;

import java.time.LocalDate;

import exceptions.PaymentException;
import interfaces.Payable;
import utils.Validator;

// Base class for all payment types (cash, card, mobile).
// Abstract because each type pays in a different way.
public abstract class Payment implements Payable {

    private int paymentId;
    private double amount;
    private LocalDate date;
    private boolean processed;   // true after processPayment() went through
    private boolean registered;  // true after a Booking accepted this payment

    @SuppressWarnings("this-escape")
    public Payment(int paymentId, double amount, LocalDate date) throws PaymentException {
        // using setters so the checks run
        setPaymentId(paymentId);
        setAmount(amount);
        setDate(date);
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) throws PaymentException {
        if (paymentId <= 0) {
            throw new PaymentException("Payment id must be more than 0");
        }
        if (registered) {
            throw new PaymentException("Payment " + this.paymentId + " is already registered, id cannot change");
        }
        this.paymentId = paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) throws PaymentException {
        if (!Validator.isValidAmount(amount)) {
            throw new PaymentException("Payment amount must be a number more than 0");
        }
        if (registered) {
            throw new PaymentException("Payment " + paymentId + " is already registered, amount cannot change");
        }
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) throws PaymentException {
        if (registered) {
            throw new PaymentException("Payment " + paymentId + " is already registered, date cannot change");
        }
        // if no date is given we use today
        if (date == null) {
            date = LocalDate.now();
        }
        if (date.isAfter(LocalDate.now())) {
            throw new PaymentException("Payment date cannot be in the future");
        }
        this.date = date;
    }

    public boolean isProcessed() {
        return processed;
    }

    public boolean isRegistered() {
        return registered;
    }

    // Booking calls these two (package-private), nobody else can fake the state.
    void markProcessed() {
        processed = true;
    }

    void markRegistered() {
        registered = true;
    }

    // each child class has its own way
    @Override
    public abstract boolean processPayment() throws PaymentException;

    // same for all payment types
    public void showReceipt() {
        System.out.println("----- Receipt -----");
        System.out.println("Payment ID : " + paymentId);
        System.out.println("Type       : " + getClass().getSimpleName());
        System.out.println("Amount     : " + amount);
        System.out.println("Date       : " + date);
        System.out.println("-------------------");
    }
}
