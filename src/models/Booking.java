package models;

import exceptions.BookingException;
import exceptions.InvalidDateException;
import exceptions.PaymentException;
import exceptions.RoomNotAvailableException;
import interfaces.Cancellable;
import interfaces.Discountable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import utils.Validator;

// Booking class. It connects one guest with one room for some dates.
// It also keeps the payments and the status of the booking.
//
// Status flow:  PENDING --(fully paid + approved)--> CONFIRMED
//               PENDING or CONFIRMED --(cancel)--> CANCELLED   (final, no way back)
// PENDING and CONFIRMED bookings block the room for their dates, CANCELLED does not.
public class Booking implements Cancellable {

    public static final String PENDING = "PENDING";
    public static final String CONFIRMED = "CONFIRMED";
    public static final String CANCELLED = "CANCELLED";

    // money is compared in cents, so 0.1 + 0.2 style errors do not matter
    private static final double CENT = 0.01;

    // every booking id that is in use, so two bookings never share an id
    private static final Set<Integer> usedIds = new HashSet<>();

    private int bookingId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private String status;      // PENDING, CONFIRMED or CANCELLED
    private double totalCost;
    private double paidAmount;
    private Guest guest;
    private Room room;
    private Payment[] payments = new Payment[0]; // array from the UML, grows when needed
    private int paymentCount = 0;

    // Throws BookingException (bad id, no guest or room), InvalidDateException (bad dates)
    // or RoomNotAvailableException (room closed or already booked for these dates).
    // If anything fails, the booking is not created and the id is not used.
    @SuppressWarnings("this-escape")
    public Booking(int bookingId, Guest guest, Room room, LocalDate in, LocalDate out)
            throws BookingException, RoomNotAvailableException {
        checkBookingId(bookingId);
        if (guest == null) {
            throw new BookingException("A booking needs a guest");
        }
        if (room == null) {
            throw new BookingException("A booking needs a room");
        }
        Validator.validateDates(in, out);
        if (!room.isAvailable()) {
            throw new RoomNotAvailableException("Room " + room.getRoomNo() + " is closed");
        }
        if (!room.isAvailable(in, out)) {
            throw new RoomNotAvailableException("Room " + room.getRoomNo()
                    + " is already booked between " + in + " and " + out);
        }

        this.guest = guest;
        this.room = room;
        this.checkInDate = in;
        this.checkOutDate = out;
        this.status = PENDING;
        this.paidAmount = 0;
        calculateTotal();

        room.addBooking(this);      // the room keeps this booking for the date checks
        this.bookingId = bookingId;
        usedIds.add(bookingId);
    }

    // true if some booking already uses this id
    public static boolean isBookingIdUsed(int id) {
        return usedIds.contains(id);
    }

    private void checkBookingId(int id) throws BookingException {
        if (id <= 0) {
            throw new BookingException("Booking id must be more than 0");
        }
        if (usedIds.contains(id)) {
            throw new BookingException("Booking id " + id + " is already used");
        }
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        if (bookingId == this.bookingId) {
            return;
        }
        if (bookingId <= 0 || usedIds.contains(bookingId)) {
            // unchecked, because the UML shows no throws for this setter
            throw new IllegalArgumentException("Booking id " + bookingId + " is not valid or already used");
        }
        usedIds.remove(this.bookingId);
        usedIds.add(bookingId);
        this.bookingId = bookingId;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    // changes only the check-in date (see changeDates for the rules)
    public void setCheckInDate(LocalDate checkInDate) throws InvalidDateException {
        if (checkInDate == null) {
            throw new InvalidDateException("Check-in date is empty");
        }
        changeDates(checkInDate, checkOutDate);
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    // changes only the check-out date (see changeDates for the rules)
    public void setCheckOutDate(LocalDate checkOutDate) throws InvalidDateException {
        if (checkOutDate == null) {
            throw new InvalidDateException("Check-out date is empty");
        }
        changeDates(checkInDate, checkOutDate);
    }

    // Moves the booking to new dates. Both dates are checked together.
    // Allowed only for a PENDING booking with no payment yet, and only if the
    // room is free on the new dates (this booking itself does not block its own room).
    public void changeDates(LocalDate in, LocalDate out) throws InvalidDateException {
        if (!PENDING.equals(status) || paymentCount > 0) {
            throw new InvalidDateException("Dates can only be changed on a pending booking with no payment");
        }
        Validator.validateDates(in, out);
        if (!room.isAvailable(in, out, this)) {
            throw new InvalidDateException("Room " + room.getRoomNo()
                    + " is not available between " + in + " and " + out);
        }
        this.checkInDate = in;
        this.checkOutDate = out;
        calculateTotal();
    }

    public String getStatus() {
        return status;
    }

    // Kept for compatibility, but it follows the same rules as confirmBooking()
    // and cancelBooking(), so the status can not be set to anything we like.
    public void setStatus(String newStatus) {
        try {
            if (CANCELLED.equals(newStatus)) {
                cancelBooking();
            } else if (CONFIRMED.equals(newStatus)) {
                confirmBooking();
            } else if (!(PENDING.equals(newStatus) && PENDING.equals(status))) {
                throw new IllegalArgumentException("Status " + newStatus + " is not allowed for booking " + bookingId);
            }
        } catch (BookingException | PaymentException e) {
            // unchecked, because the UML shows no throws for this setter
            throw new IllegalStateException(e.getMessage(), e);
        }
    }

    // PENDING or CONFIRMED, it means the booking holds its room
    public boolean isActive() {
        return !CANCELLED.equals(status);
    }

    // do the dates of this booking cross the range [from, to)? Same day check-out/check-in is ok.
    public boolean overlaps(LocalDate from, LocalDate to) {
        return checkInDate.isBefore(to) && from.isBefore(checkOutDate);
    }

    // nights x room price, then the discount if the guest has one.
    // After the first payment the price is locked, so old payments stay correct.
    public double calculateTotal() {
        if (paidAmount > 0) {
            return totalCost;
        }
        if (checkInDate == null || checkOutDate == null || room == null) {
            totalCost = 0;
            return totalCost;
        }
        long nights = ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        double total = nights * room.getPrice();

        if (guest instanceof Discountable) {
            double discount = ((Discountable) guest).getDiscount();
            // getDiscount() is a percent (10.0 = 10%). A small value like 0.10 is a fraction.
            if (discount >= 1) {
                discount = discount / 100;
            }
            if (discount < 0) {
                discount = 0;
            }
            total = total - (total * discount);
        }
        totalCost = Math.round(total * 100) / 100.0;
        return totalCost;
    }

    // Processes the payment and, only if it worked, saves it in this booking.
    // Rules: payment must exist, booking must not be cancelled, the payment must not be
    // registered before (here or in another booking), the id must be new in this booking
    // and the amount must not be more than the remaining balance.
    public void addPayment(Payment p) throws PaymentException {
        if (p == null) {
            throw new PaymentException("Payment is empty");
        }
        if (!isActive()) {
            throw new PaymentException("Booking " + bookingId + " is cancelled, cannot add payment");
        }
        if (p.isRegistered()) {
            throw new PaymentException("Payment " + p.getPaymentId() + " is already registered");
        }
        for (int i = 0; i < paymentCount; i++) {
            Payment old = payments[i];
            if (old.getPaymentId() == p.getPaymentId()) {
                throw new PaymentException("Payment id " + p.getPaymentId()
                        + " is already used in booking " + bookingId);
            }
        }
        if (!Validator.isValidAmount(p.getAmount())) {
            throw new PaymentException("Payment amount must be a number more than 0");
        }
        if (toCents(p.getAmount()) > toCents(totalCost) - toCents(paidAmount)) {
            throw new PaymentException("Amount " + p.getAmount()
                    + " is more than the remaining bill " + getRemainingBalance());
        }

        // money is taken first, the record is saved only after it succeeded
        if (!p.isProcessed()) {
            if (!p.processPayment()) {
                throw new PaymentException("Payment " + p.getPaymentId() + " was not successful");
            }
            p.markProcessed();
        }
        p.markRegistered();
        if (paymentCount == payments.length) {
            payments = Arrays.copyOf(payments, Math.max(2, payments.length * 2));
        }
        payments[paymentCount++] = p;
        paidAmount = (toCents(paidAmount) + toCents(p.getAmount())) / 100.0;
    }

    private static long toCents(double money) {
        return Math.round(money * 100);
    }

    // how much the guest still has to pay (never below 0)
    public double getRemainingBalance() {
        long left = toCents(totalCost) - toCents(paidAmount);
        return left <= 0 ? 0 : left / 100.0;
    }

    public boolean isFullyPaid() {
        return totalCost > 0 && getRemainingBalance() < CENT / 2;
    }

    // can confirm only when the full bill is paid
    public void confirmBooking() throws PaymentException {
        if (CANCELLED.equals(status)) {
            throw new PaymentException("Booking " + bookingId + " is cancelled, cannot confirm");
        }
        if (CONFIRMED.equals(status)) {
            throw new PaymentException("Booking " + bookingId + " is already confirmed");
        }
        if (!isFullyPaid()) {
            throw new PaymentException("Booking " + bookingId + " is not fully paid yet");
        }
        status = CONFIRMED;
    }

    // the room is free again because a cancelled booking does not block any dates
    @Override
    public void cancelBooking() throws BookingException {
        if (CANCELLED.equals(status)) {
            throw new BookingException("Booking " + bookingId + " is already cancelled");
        }
        status = CANCELLED;
    }

    // small getters, other classes need these
    public double getTotalCost() {
        return totalCost;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public Guest getGuest() {
        return guest;
    }

    public Room getRoom() {
        return room;
    }

    // read only view of the payments
    public List<Payment> getPayments() {
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(payments, paymentCount)));
    }

    public int getPaymentCount() {
        return paymentCount;
    }
}
