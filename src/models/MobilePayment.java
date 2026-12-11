package models;

import java.time.LocalDate;

import exceptions.PaymentException;

// Payment with mobile banking (like bKash or Nagad).
// It needs a transaction id.
public class MobilePayment extends Payment {

    private String transactionId;

    @SuppressWarnings("this-escape")
    public MobilePayment(int paymentId, double amount, LocalDate date, String transactionId)
            throws PaymentException {
        super(paymentId, amount, date);
        setTransactionId(transactionId);
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    @Override
    public boolean processPayment() throws PaymentException {
        // no transaction id means we cannot confirm the payment
        if (transactionId == null || transactionId.trim().isEmpty()) {
            throw new PaymentException("Transaction id is required for mobile payment");
        }
        System.out.println("Mobile payment of " + getAmount() + " done. TrxID: " + transactionId);
        return true;
    }
}
