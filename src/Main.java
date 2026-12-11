import exceptions.BookingException;
import exceptions.HotelException;
import exceptions.InvalidCardException;
import exceptions.InvalidDateException;
import exceptions.InvalidNameException;
import exceptions.InvalidPriceException;
import exceptions.InvalidSalaryException;
import exceptions.PaymentException;
import exceptions.RoomNotAvailableException;
import interfaces.Cancellable;
import interfaces.Discountable;
import java.time.LocalDate;
import models.Admin;
import models.Booking;
import models.CardPayment;
import models.CashPayment;
import models.Chef;
import models.CorporateGuest;
import models.Driver;
import models.Housekeeper;
import models.Manager;
import models.MobilePayment;
import models.Payment;
import models.Receptionist;
import models.RegularGuest;
import models.Room;
import models.Security;
import models.SystemAdmin;
import models.User;
import models.VIPGuest;
import models.Waiter;

// Main class. A simple demo of the whole hotel system, no menu.
// It makes guests, staff, rooms, bookings and payments and then
// shows overloading, overriding, polymorphism, interfaces and exceptions.
public class Main {

    public static void main(String[] args) {
        LocalDate today = LocalDate.now();

        // ---------- rooms ----------
        Room room1 = new Room(101, "Single", 2000, true);
        Room room2 = new Room(202, "Double", 3500, true);
        Room room3 = new Room(303, "Suite", 6000, true);
        Room room4 = new Room(404, "Deluxe", 4500, true);

        // ---------- guests ----------
        RegularGuest regular = new RegularGuest(1, "Rahim Uddin", "01711111111", "NID-1001", 2);
        VIPGuest vip = new VIPGuest(2, "Karim Hasan", "01822222222", "NID-1002", 2);
        CorporateGuest corporate = new CorporateGuest(3, "Nusrat Jahan", "01933333333",
                "NID-1003", "Tech Valley Ltd");

        // ---------- staff and admins ----------
        Manager manager = new Manager(10, "Sakib Ahmed", "01744444444", 101, 60000, "Front Office");
        Receptionist receptionist = new Receptionist(11, "Mitu Akter", "01755555555", 102, 25000, "Morning");
        Housekeeper housekeeper = new Housekeeper(12, "Jamal Mia", "01766666666", 103, 15000, 2);
        Chef chef = new Chef(13, "Babul Khan", "01777777777", 104, 30000, "Bengali");
        Waiter waiter = new Waiter(14, "Rony Das", "01788888888", 105, 18000, 5);
        Security security = new Security(15, "Hasan Ali", "01799999999", 106, 17000, 1);
        Driver driver = new Driver(16, "Salam Sheikh", "01611111111", 107, 20000, "Dhaka-Metro-1234");
        Admin admin = new Admin(20, "Tania Sultana", "01622222222", 1);
        SystemAdmin sysAdmin = new SystemAdmin(21, "Imran Hossain", "01633333333", 2, 5);

        // ---------- polymorphism with User[] ----------
        System.out.println("===== 1. Polymorphism with User[] (overriding getRole and showInfo) =====");
        User[] users = {regular, vip, corporate, manager, receptionist, housekeeper,
                chef, waiter, security, driver, admin, sysAdmin};
        for (User u : users) {
            System.out.println("--- " + u.getRole() + " ---");
            u.showInfo(); // each class prints its own info
            if (u instanceof Discountable) {
                System.out.println("Discount: " + ((Discountable) u).getDiscount());
            }
        }

        System.out.println();
        System.out.println("===== 2. Staff work =====");
        receptionist.viewSchedule();
        housekeeper.cleanRoom();
        chef.cookFood();
        waiter.takeOrder();
        security.checkVisitor();
        driver.pickGuest();
        admin.generateReports();
        sysAdmin.resetPassword();

        // ---------- bookings ----------
        System.out.println();
        System.out.println("===== 3. Bookings (overloading bookRoom) =====");
        Booking b1 = null, b2 = null, b3 = null, b4 = null;
        try {
            // bookRoom with parameters
            regular.bookRoom(room1, today.plusDays(1), today.plusDays(4));
            vip.bookRoom(room2, today.plusDays(2), today.plusDays(5));
            corporate.bookRoom(room3, today.plusDays(3), today.plusDays(5));
            regular.bookRoom(room4, today.plusDays(10), today.plusDays(12));

            // the guest keeps the bookings, get the last one of each guest
            b1 = regular.getBookings()[0];
            b2 = vip.getBookings()[vip.getBookingCount() - 1];
            b3 = corporate.getBookings()[corporate.getBookingCount() - 1];
            b4 = regular.getBookings()[regular.getBookingCount() - 1];
        } catch (RoomNotAvailableException e) {
            System.out.println("Room problem: " + e.getMessage());
        } catch (InvalidDateException e) {
            System.out.println("Date problem: " + e.getMessage());
        }

        // bookRoom without parameters (the other version)
        try {
            vip.bookRoom();
        } catch (RoomNotAvailableException e) {
            System.out.println("bookRoom() with no room: " + e.getMessage());
        }

        if (b1 == null || b2 == null || b3 == null || b4 == null) {
            System.out.println("Bookings were not created, stopping the demo.");
            return;
        }

        System.out.println("Booking " + b1.getBookingId() + " (regular) total: " + b1.calculateTotal());
        System.out.println("Booking " + b2.getBookingId() + " (VIP) total: " + b2.calculateTotal());
        System.out.println("Booking " + b3.getBookingId() + " (corporate) total: " + b3.calculateTotal());
        System.out.println("Booking " + b4.getBookingId() + " (regular) total: " + b4.calculateTotal());

        // ---------- payments ----------
        System.out.println();
        System.out.println("===== 4. Payments (polymorphism with Payment[]) =====");
        // addPayment() calls processPayment() of the real payment type first (polymorphism)
        // and saves the payment in the booking only when it worked.
        Payment[] payments = new Payment[3];
        try {
            // the constructors can throw PaymentException if the amount is wrong
            payments[0] = new CashPayment(1, b1.calculateTotal(), today);
            payments[1] = new CardPayment(2, b2.calculateTotal(), today, "1234567812345678");
            payments[2] = new MobilePayment(3, b3.calculateTotal(), today, "TXN-889900");
        } catch (PaymentException e) {
            System.out.println("Could not create payments: " + e.getMessage());
            return;
        }
        Booking[] paidBookings = {b1, b2, b3};

        for (int i = 0; i < payments.length; i++) {
            try {
                // each payment type has its own processPayment
                paidBookings[i].addPayment(payments[i]);
                payments[i].showReceipt();
            } catch (PaymentException e) {
                System.out.println("Payment failed: " + e.getMessage());
            }
        }

        // only half payment for booking 4
        try {
            Payment half = new CashPayment(4, b4.calculateTotal() / 2, today);
            b4.addPayment(half);
            System.out.println("Half payment added to booking " + b4.getBookingId()
                    + ", remaining " + b4.getRemainingBalance());

            // this one is more than the remaining bill, so it should fail
            Payment tooMuch = new CashPayment(5, b4.calculateTotal(), today);
            b4.addPayment(tooMuch);
        } catch (PaymentException e) {
            System.out.println("Checked exception (PaymentException): " + e.getMessage());
        }

        // ---------- approve and cancel ----------
        System.out.println();
        System.out.println("===== 5. Manager approve and cancel (overloading approveBooking) =====");
        try {
            manager.approveBooking(b1);          // version with a booking
            manager.setCurrentBooking(b2);
            manager.approveBooking();            // version without parameter
            manager.approveBill();
            manager.approveBooking(b3);
            System.out.println("Room " + room3.getRoomNo() + " free for booking 3 dates? "
                    + room3.isAvailable(b3.getCheckInDate(), b3.getCheckOutDate()));

            manager.cancelBooking();             // cancels booking 3
            System.out.println("Room " + room3.getRoomNo() + " free for booking 3 dates after cancel? "
                    + room3.isAvailable(b3.getCheckInDate(), b3.getCheckOutDate()));
        } catch (PaymentException | BookingException e) {
            System.out.println("Manager problem: " + e.getMessage());
        }

        // booking 4 is not fully paid, so approve must fail
        try {
            manager.approveBooking(b4);
        } catch (PaymentException e) {
            System.out.println("Not approved (PaymentException): " + e.getMessage());
        } catch (BookingException e) {
            System.out.println("Not approved (BookingException): " + e.getMessage());
        }

        // bill check on the same booking
        try {
            manager.approveBill();
        } catch (PaymentException e) {
            System.out.println("Bill not approved: " + e.getMessage());
        }

        // ---------- interface Cancellable ----------
        System.out.println();
        System.out.println("===== 6. Interfaces and checked exceptions =====");
        Cancellable c = b3; // booking 3 is already cancelled
        try {
            c.cancelBooking();
        } catch (BookingException e) {
            System.out.println("Cancel again failed (BookingException): " + e.getMessage());
        } finally {
            System.out.println("Finally block: cancel check finished");
        }

        // room 1 is booked on these dates (booking 1 is confirmed)
        try {
            corporate.bookRoom(room1, today.plusDays(1), today.plusDays(2));
        } catch (RoomNotAvailableException e) {
            System.out.println("Checked exception (RoomNotAvailableException): " + e.getMessage());
        } finally {
            System.out.println("Finally block: room booking check finished");
        }

        // receptionist who is off duty
        try {
            receptionist.checkIn(); // morning shift, works fine
            receptionist.setShift("Off");
            receptionist.checkIn(); // this one throws
        } catch (BookingException e) {
            System.out.println("Checked exception (BookingException): " + e.getMessage());
        }

        // ---------- unchecked exceptions ----------
        System.out.println();
        System.out.println("===== 7. Unchecked exceptions =====");
        try {
            room1.setPrice(-500);
        } catch (InvalidPriceException e) {
            System.out.println("InvalidPriceException: " + e.getMessage());
        }
        try {
            regular.setName("");
        } catch (InvalidNameException e) {
            System.out.println("InvalidNameException: " + e.getMessage());
        }
        try {
            manager.setSalary(-1000);
        } catch (InvalidSalaryException e) {
            System.out.println("InvalidSalaryException: " + e.getMessage());
        }
        try {
            new CardPayment(9, 100, today, "123");
        } catch (InvalidCardException e) {
            System.out.println("InvalidCardException: " + e.getMessage());
        } catch (PaymentException e) {
            System.out.println("PaymentException: " + e.getMessage());
        }
        try {
            // check-out is before check-in
            regular.bookRoom(room4, today.plusDays(5), today.plusDays(2));
        } catch (InvalidDateException e) {
            System.out.println("InvalidDateException: " + e.getMessage());
        } catch (RoomNotAvailableException e) {
            System.out.println("RoomNotAvailableException: " + e.getMessage());
        }

        // HotelException catches all the checked hotel errors in one place
        try {
            b2.cancelBooking();
            b2.cancelBooking(); // second time fails
        } catch (HotelException e) {
            System.out.println("HotelException caught: " + e.getMessage());
        } finally {
            System.out.println("Finally block: booking demo finished");
        }

        demoAvailabilityAndPaymentRules(regular, vip, corporate, room1, room2, room3, today);
    }

    // Part 8: date based room availability and the payment rules
    private static void demoAvailabilityAndPaymentRules(RegularGuest regular, VIPGuest vip,
            CorporateGuest corporate, Room room1, Room room2, Room room3, LocalDate today) {
        System.out.println();
        System.out.println("===== 8. Date based availability =====");
        // room 1 is booked (and confirmed) from today+1 to today+4
        System.out.println("Room 101 free today+4 to today+6 (starts on check-out day)? "
                + room1.isAvailable(today.plusDays(4), today.plusDays(6)));
        System.out.println("Room 101 free today+3 to today+6 (overlaps)? "
                + room1.isAvailable(today.plusDays(3), today.plusDays(6)));
        try {
            vip.bookRoom(room1, today.plusDays(4), today.plusDays(6)); // different dates, allowed
        } catch (HotelException e) {
            System.out.println("Unexpected: " + e.getMessage());
        }
        try {
            // overlaps with the VIP booking we just made
            corporate.bookRoom(room1, today.plusDays(5), today.plusDays(7));
        } catch (HotelException e) {
            System.out.println("Overlap blocked: " + e.getMessage());
        }
        try {
            // booking 3 was cancelled, so room 303 is free on its old dates
            corporate.bookRoom(room3, today.plusDays(3), today.plusDays(5));
        } catch (HotelException e) {
            System.out.println("Unexpected: " + e.getMessage());
        }
        try {
            // the room is closed, so no date is possible
            room2.setAvailable(false);
            regular.bookRoom(room2, today.plusDays(20), today.plusDays(21));
        } catch (HotelException e) {
            System.out.println("Closed room: " + e.getMessage());
        } finally {
            room2.setAvailable(true);
        }

        System.out.println();
        System.out.println("===== 9. Payment rules =====");
        Booking target = vip.getBookings()[vip.getBookingCount() - 1]; // pending, nothing paid
        try {
            target.addPayment(new CashPayment(50, -10, today));
        } catch (PaymentException e) {
            System.out.println("Negative amount: " + e.getMessage());
        }
        try {
            target.addPayment(new CashPayment(51, Double.NaN, today));
        } catch (PaymentException e) {
            System.out.println("Invalid amount: " + e.getMessage());
        }
        try {
            target.addPayment(new CashPayment(52, target.getTotalCost() + 1, today));
        } catch (PaymentException e) {
            System.out.println("Overpayment: " + e.getMessage());
        }
        try {
            Payment first = new CashPayment(53, target.getTotalCost() / 2, today);
            target.addPayment(first);
            target.addPayment(first); // same object again
        } catch (PaymentException e) {
            System.out.println("Duplicate payment: " + e.getMessage());
        }
        try {
            new Manager(99, "Test Manager", "01700000000", 999, 1000, "Test").approveBooking(target);
        } catch (HotelException e) {
            System.out.println("Confirm before full payment: " + e.getMessage());
        }
        try {
            target.addPayment(new MobilePayment(54, target.getRemainingBalance(), today, "TXN-1"));
            System.out.println("Booking " + target.getBookingId() + " fully paid? " + target.isFullyPaid()
                    + ", payments: " + target.getPaymentCount());
            target.cancelBooking();
            target.addPayment(new CashPayment(55, 1, today));
        } catch (HotelException e) {
            System.out.println("Cancelled booking: " + e.getMessage());
        }
    }
}
