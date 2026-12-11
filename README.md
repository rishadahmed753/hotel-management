# Hotel Management System

A console based Hotel Management System made for our OOP lab project in Java.

## Description

The system manages guests, staff, rooms, bookings and payments of a hotel.
A guest can book a room, pay the bill in different ways (cash, card or mobile)
and the manager approves or cancels the booking. The project shows the main OOP
ideas: inheritance, abstract classes, interfaces, overloading, overriding,
polymorphism and exception handling.

## Features

- Three guest types: RegularGuest, VIPGuest and CorporateGuest (VIP and Corporate get a discount)
- Staff types: Manager, Receptionist, Housekeeper, Chef, Waiter, Security and Driver
- Admin and SystemAdmin
- Room booking with date check and automatic total cost
- Cash, Card and Mobile payments (many payments can be added to one booking)
- Manager can approve a bill, approve a booking and cancel a booking
- Own exception classes (checked and unchecked) handled with try / catch / finally
- Date-range room availability (no overlapping bookings, cancelled bookings free the room)
- Safe payments (no overpayment, no duplicates, remaining balance, dynamic list)
- Method overloading (`bookRoom`, `approveBooking`, `Room.isAvailable`) and overriding (`getRole`, `showInfo`, `processPayment`)

## Requirements

- Java 17 or newer
- No database and no external library

## Project Structure

```
src/
  Main.java
  exceptions/   HotelException and its subclasses
  interfaces/   Discountable, Cancellable, Payable
  models/       User, Guest, Staff, Booking, Room, Payment and the child classes
  utils/        Validator
```

## How to Build

Run this from the project folder (the folder that contains `src`):

```
javac -d out src/Main.java src/exceptions/*.java src/interfaces/*.java src/models/*.java src/utils/*.java
```

## How to Run

```
java -cp out Main
```

## Exception Classes

We have two kinds of exceptions and they do not have the same parent:

| Kind | Classes | Extends |
|------|---------|---------|
| Checked | BookingException, PaymentException, RoomNotAvailableException | HotelException (which extends Exception) |
| Unchecked | InvalidNameException, InvalidPhoneException, InvalidSalaryException, InvalidDateException, InvalidCardException, InvalidPriceException | RuntimeException |

The unchecked ones are not children of HotelException, because Java does not let one
class be checked and unchecked at the same time. So `catch (HotelException e)` only
catches the three checked ones.

## Sample Output

The demo has no menu, it runs by itself and prints 9 parts (run it to see all of them). This is the output of
parts 3 to 7 (booking, payment, manager and exceptions). Dates in the receipts
will be different on your computer.

```
===== 3. Bookings (overloading bookRoom) =====
Booking 101 (regular) total: 6000.0
Booking 201 (VIP) total: 9450.0
Booking 301 (corporate) total: 10200.0
Booking 102 (regular) total: 9000.0

===== 4. Payments (polymorphism with Payment[]) =====
Cash payment of 6000.0 received
----- Receipt -----
Payment ID : 1
Type       : CashPayment
Amount     : 6000.0
Date       : 2026-12-11
-------------------
Card payment of 9450.0 done with card ending 5678
----- Receipt -----
Payment ID : 2
Type       : CardPayment
Amount     : 9450.0
Date       : 2026-12-11
-------------------
Mobile payment of 10200.0 done. TrxID: TXN-889900
----- Receipt -----
Payment ID : 3
Type       : MobilePayment
Amount     : 10200.0
Date       : 2026-12-11
-------------------
Cash payment of 4500.0 received
Half payment added to booking 102
Checked exception (PaymentException): Amount 9000.0 is more than the remaining bill 4500.0

===== 5. Manager approve and cancel (overloading approveBooking) =====
Booking 101 approved by manager Sakib Ahmed
Booking 201 approved by manager Sakib Ahmed
Bill approved for booking 201 by manager Sakib Ahmed
Booking 301 approved by manager Sakib Ahmed
Room 303 available? false
Booking 301 cancelled by manager Sakib Ahmed
Room 303 available after cancel? true
Not approved (PaymentException): Booking 102 is not fully paid yet
Bill not approved: Bill of booking 102 is not fully paid. Paid 4500.0 of 9000.0

===== 6. Interfaces and checked exceptions =====
Cancel again failed (BookingException): Booking 301 is already cancelled
Finally block: cancel check finished
Checked exception (RoomNotAvailableException): This room is not available
Finally block: room booking check finished
Mitu Akter checked in the guest at the Morning shift
Checked exception (BookingException): Mitu Akter is off duty, cannot do check-in

===== 7. Unchecked exceptions =====
InvalidPriceException: Price must be more than 0
InvalidNameException: Name cannot be empty
InvalidSalaryException: Salary must be more than 0
InvalidCardException: Card number must be exactly 16 digits
InvalidDateException: Check-out must be after check-in
HotelException caught: Booking 201 is already cancelled
Finally block: demo finished
```

## Team

See [TEAM.md](TEAM.md).

## Final verification

The project was compiled with Java 17 using `javac -Xlint:all` and completed with zero compiler warnings in the final refinement pass. The console demonstration (`Main`) also executed successfully. These checks confirm compilation and the demonstration flow; they are not a substitute for a full automated unit-test suite.
