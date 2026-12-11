# Hotel Management System

A Java-based Hotel Management System developed as a university Object-Oriented Programming (OOP) Lab project.

The project demonstrates core Java OOP principles through a structured hotel management application, including room reservations, guest management, staff management, booking approval, payment processing, and custom exception handling.

## Project Overview

The system is designed to demonstrate practical applications of Object-Oriented Programming using Java 17.

### Main Features

- Guest and User Management
- Room Management
- Hotel Booking and Reservation
- Manager Booking Approval
- Multiple Guest Categories
- Cash, Card and Mobile Payment
- Partial and Full Payment Management
- Booking Cancellation
- Input Validation
- Custom Exception Handling

---

# Object-Oriented Programming Concepts

This project demonstrates the major OOP concepts through practical implementations.

## 1. Encapsulation

- Class attributes are maintained using private access modifiers.
- Public getters and setters provide controlled access to object data.
- Validation is performed when necessary to maintain data integrity.

## 2. Inheritance

The project uses inheritance to establish reusable class relationships.

### User Hierarchy

- User (Abstract Class)
  - Guest
    - RegularGuest
    - VIPGuest
    - CorporateGuest
  - Staff
    - Receptionist
    - Housekeeper
    - Chef
    - Waiter
    - Security
    - Driver
    - Manager
  - Admin
    - SystemAdmin

## 3. Abstraction

Two abstract classes are used:

- `User` – Defines common user properties and abstract behavior such as `getRole()`.
- `Payment` – Defines common payment properties and abstract payment processing behavior.

These classes provide a common structure for their subclasses.

## 4. Polymorphism

Runtime polymorphism is demonstrated through method overriding.

Examples:

- `getRole()` is overridden by different User subclasses.
- `showInfo()` is overridden by relevant subclasses.
- `processPayment()` is implemented differently by CashPayment, CardPayment and MobilePayment.

The system also demonstrates polymorphism through parent-class references and child-class objects.

## 5. Method Overloading

Method overloading is demonstrated through:

- `bookRoom()` in the Guest class.
- `approveBooking()` in the Manager class.

These methods support different parameter lists while maintaining the same method name.

## 6. Method Overriding

Method overriding is an important part of this project.

Examples include:

| Parent Method | Implementing Classes |
|---|---|
| `getRole()` | Guest, Staff, Admin and their subclasses |
| `showInfo()` | Guest, Staff and Admin subclasses |
| `processPayment()` | CashPayment, CardPayment, MobilePayment |

The subclasses provide their own implementations of inherited methods.

---

# Interface Implementation

The project uses three interfaces to demonstrate abstraction and contract-based programming.

### 1. Cancellable

Implemented by:
- Booking
- Guest
- Manager

Defines cancellation-related behavior.

### 2. Discountable

Implemented by:
- VIPGuest
- CorporateGuest

Defines discount-related behavior.

### 3. Payable

Implemented by:
- Payment

Defines the payment processing contract.

Interfaces help maintain consistent behavior across different classes.

---

# Exception Handling

Custom Exception Handling is one of the major features of this project.

The project uses a custom exception hierarchy with `HotelException` as the base exception class.

## Checked Exceptions

These exceptions are used for recoverable application-level operations.

- `BookingException`
- `PaymentException`
- `RoomNotAvailableException`

## Unchecked Exceptions

These exceptions handle invalid input and validation-related problems.

- `InvalidNameException`
- `InvalidPhoneException`
- `InvalidSalaryException`
- `InvalidDateException`
- `InvalidCardException`
- `InvalidPriceException`

## Exception Handling Techniques

The project demonstrates:

- Custom exception creation.
- Checked and unchecked exceptions.
- Exception propagation using `throws`.
- Exception handling using `try-catch`.
- Resource and execution flow management using `finally`.
- Meaningful validation error messages.

Exception handling is applied to booking, payment, user information, room management and input validation.

---

# Project Structure

```text
HotelManagement/
│
├── src/
│   ├── Main.java
│   │
│   ├── models/
│   │   ├── User.java
│   │   ├── Guest.java
│   │   ├── RegularGuest.java
│   │   ├── VIPGuest.java
│   │   ├── CorporateGuest.java
│   │   ├── Staff.java
│   │   ├── Admin.java
│   │   ├── SystemAdmin.java
│   │   ├── Manager.java
│   │   ├── Receptionist.java
│   │   ├── Housekeeper.java
│   │   ├── Chef.java
│   │   ├── Waiter.java
│   │   ├── Security.java
│   │   ├── Driver.java
│   │   ├── Room.java
│   │   ├── Booking.java
│   │   ├── Payment.java
│   │   ├── CashPayment.java
│   │   ├── CardPayment.java
│   │   └── MobilePayment.java
│   │
│   ├── interfaces/
│   │   ├── Cancellable.java
│   │   ├── Discountable.java
│   │   └── Payable.java
│   │
│   ├── exceptions/
│   │   ├── HotelException.java
│   │   ├── BookingException.java
│   │   ├── PaymentException.java
│   │   ├── RoomNotAvailableException.java
│   │   ├── InvalidNameException.java
│   │   ├── InvalidPhoneException.java
│   │   ├── InvalidSalaryException.java
│   │   ├── InvalidDateException.java
│   │   ├── InvalidCardException.java
│   │   └── InvalidPriceException.java
│   │
│   └── utils/
│       └── Validator.java
│
├── README.md
├── CHANGELOG.md
├── TEAM.md
└── .gitignore
