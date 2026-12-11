package models;

import exceptions.BookingException;
import exceptions.PaymentException;
import interfaces.Cancellable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Manager class. A manager is a staff member who approves bookings and bills.
// The methods without a parameter work on the booking the manager is
// handling right now (currentBooking).
public class Manager extends Staff implements Cancellable {

    private String department;
    private Booking currentBooking; // the booking the manager is working on
    private final List<Booking> approvedBookings = new ArrayList<>(); // Manager approves 0..* Bookings

    @SuppressWarnings("this-escape")
    public Manager(int userId, String name, String phone, int staffId, double salary,
                   String department) {
        super(userId, name, phone, staffId, salary);
        setDepartment(department);
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    // choose which booking the manager handles
    public void setCurrentBooking(Booking currentBooking) {
        this.currentBooking = currentBooking;
    }

    public Booking getCurrentBooking() {
        return currentBooking;
    }

    // all bookings this manager approved (read only)
    public List<Booking> getApprovedBookings() {
        return Collections.unmodifiableList(approvedBookings);
    }

    // bill can be approved only if the guest paid everything
    public void approveBill() throws PaymentException {
        if (currentBooking == null) {
            throw new PaymentException("No booking selected for bill approval");
        }
        if (!currentBooking.isActive()) {
            throw new PaymentException("Booking " + currentBooking.getBookingId()
                    + " is cancelled, bill cannot be approved");
        }
        if (!currentBooking.isFullyPaid()) {
            throw new PaymentException("Bill of booking " + currentBooking.getBookingId()
                    + " is not fully paid. Paid " + currentBooking.getPaidAmount()
                    + " of " + currentBooking.getTotalCost()
                    + " (remaining " + currentBooking.getRemainingBalance() + ")");
        }
        System.out.println("Bill approved for booking " + currentBooking.getBookingId()
                + " by manager " + getName());
    }

    // first version, uses the current booking
    public void approveBooking() throws PaymentException, BookingException {
        if (currentBooking == null) {
            throw new BookingException("No booking selected to approve");
        }
        approveBooking(currentBooking);
    }

    // second version, booking comes as a parameter (overloading)
    public void approveBooking(Booking b) throws PaymentException, BookingException {
        if (b == null) {
            throw new BookingException("No booking to approve");
        }
        if (!b.isActive()) {
            throw new BookingException("Booking " + b.getBookingId() + " is cancelled, cannot approve");
        }
        if (Booking.CONFIRMED.equals(b.getStatus())) {
            throw new BookingException("Booking " + b.getBookingId() + " is already confirmed");
        }
        currentBooking = b;
        b.confirmBooking(); // throws PaymentException if not fully paid (room is held by the booking dates)
        if (!approvedBookings.contains(b)) {
            approvedBookings.add(b);
        }
        System.out.println("Booking " + b.getBookingId() + " approved by manager " + getName());
    }

    @Override
    public void cancelBooking() throws BookingException {
        if (currentBooking == null) {
            throw new BookingException("No booking selected to cancel");
        }
        currentBooking.cancelBooking();
        System.out.println("Booking " + currentBooking.getBookingId()
                + " cancelled by manager " + getName());
    }

    @Override
    public String getRole() {
        return "Manager";
    }
}
