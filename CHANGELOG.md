# Changelog (code improvement round)

Package structure, classes, OOP demos, Java 17, console only: all unchanged.

## Booking and room availability
- Room keeps a list of its bookings. New overloaded `isAvailable(from, to)` and `isAvailable(from, to, ignore)` check dates as [in, out), so check-out day = next check-in day is allowed.
- `Room.isAvailable()` / `setAvailable()` now mean "room is in service" (closed for repair or not).
- Overlapping bookings are rejected; different dates for the same room are allowed.
- CANCELLED bookings no longer block a room (PENDING and CONFIRMED do).
- Booking constructor checks: id > 0 and unique, guest/room not null, valid dates, room free. Nothing is created if a check fails.
- `setStatus()` can no longer set any random value; `changeDates()` added (only pending + unpaid, re-checks the room).
- `Guest.bookRoom(room, from, to)` now also `throws BookingException`. Bookings list is an ArrayList, the limit of 10 counts only active bookings, ids never repeat.
- Fixed: a discount value of exactly 1 was treated as 100%.

## Payments
- Amount must be a real number > 0 (NaN/Infinity rejected), id > 0, date not in the future.
- `Booking.addPayment()` now runs `processPayment()` (polymorphism) and saves the payment only if it succeeded.
- Blocked: overpayment, cancelled booking, same payment twice, same payment id twice in a booking.
- Money is compared in cents; new `getRemainingBalance()`; price is locked after the first payment.
- Payment array replaced by `ArrayList` (`getPayments()` returns a read-only `List<Payment>`).
- `confirmBooking()` needs PENDING + fully paid.

## Final refinement (2026-12-12)
- Added `serialVersionUID` to all custom exception classes.
- Prevented payment dates from changing after a payment is registered.
- Masked card numbers returned by `CardPayment.getCardNumber()` and prevented card details from changing after registration.
- Documented narrowly scoped constructor lint suppressions for intentional validated-setter initialization patterns.
- Verified Java compilation with `javac -Xlint:all` (zero warnings) and successful `Main` execution.

## UML match pass (code made to follow the UML diagram)
- `Booking.payments` is now a real `Payment[]` (grows automatically), as the UML shows.
- `Guest.bookRoom(room, from, to)` now throws only `RoomNotAvailableException, InvalidDateException` (an internal `BookingException` is converted).
- `Booking.confirmBooking()` now throws only `PaymentException` (cancelled / already confirmed use `PaymentException`).
- `Booking.setBookingId()` and `Booking.setStatus()` have no checked `throws` (invalid values throw unchecked `IllegalArgumentException` / `IllegalStateException`).
- `Manager` now keeps the list of bookings it approved (`getApprovedBookings()`), so the "Manager approves 0..* Bookings" association exists in code.
- `Main` updated for the changed signatures. Demo output is identical to before; compiled with `-Xlint:all`, zero warnings.
- Helper members that are not drawn in the UML (kept as private/support code): `Room.isAvailable(from,to[,ignore])`, `Room.getBookings()`, `Booking.changeDates()/getRemainingBalance()/isActive()/overlaps()`, `Guest.addBooking()/getBookings()`, `Manager.currentBooking`, `Payment.processed/registered`.
