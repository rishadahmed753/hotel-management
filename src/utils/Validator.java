package utils;

import java.time.LocalDate;

import exceptions.InvalidCardException;
import exceptions.InvalidDateException;
import exceptions.InvalidNameException;
import exceptions.InvalidPhoneException;
import exceptions.InvalidPriceException;
import exceptions.InvalidSalaryException;

// Helper class to check user input. All methods are static so we
// can call them like Validator.validateName(name) from the setters.
public final class Validator {

    // private constructor, no one should make an object of this
    private Validator() {
    }

    // name must not be empty and only letters and spaces
    public static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidNameException("Name cannot be empty");
        }
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (!Character.isLetter(c) && c != ' ') {
                throw new InvalidNameException("Name can only have letters and spaces");
            }
        }
    }

    // phone must be exactly 11 digits
    public static void validatePhone(String phone) {
        if (phone == null || !phone.matches("\\d{11}")) {
            throw new InvalidPhoneException("Phone number must be exactly 11 digits");
        }
    }

    public static void validateSalary(double salary) {
        if (salary <= 0) {
            throw new InvalidSalaryException("Salary must be more than 0");
        }
    }

    public static void validatePrice(double price) {
        if (price <= 0) {
            throw new InvalidPriceException("Price must be more than 0");
        }
    }

    // card number must be exactly 16 digits
    public static void validateCardNumber(String cardNumber) {
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            throw new InvalidCardException("Card number must be exactly 16 digits");
        }
    }

    // check-in cannot be in the past and check-out must be after check-in
    public static void validateDates(LocalDate in, LocalDate out) {
        if (in == null || out == null) {
            throw new InvalidDateException("Dates cannot be null");
        }
        if (in.isBefore(LocalDate.now())) {
            throw new InvalidDateException("Check-in date cannot be in the past");
        }
        if (!out.isAfter(in)) {
            throw new InvalidDateException("Check-out must be after check-in");
        }
    }

    // payment amount must be a real number more than 0 (NaN and infinity are not valid)
    public static boolean isValidAmount(double amount) {
        return !Double.isNaN(amount) && !Double.isInfinite(amount) && amount > 0;
    }
}
