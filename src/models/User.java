package models;

import exceptions.InvalidNameException;
import exceptions.InvalidPhoneException;
import utils.Validator;

// Base class for every person in the hotel (guest, staff, admin).
// It is abstract so we cannot make a plain User object.
public abstract class User {

    private int userId;
    private String name;
    private String phone;

    @SuppressWarnings("this-escape")
    public User(int userId, String name, String phone) {
        // using the setters so the validation also runs here
        setUserId(userId);
        setName(name);
        setPhone(phone);
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws InvalidNameException {
        Validator.validateName(name);
        this.name = name.trim();
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) throws InvalidPhoneException {
        Validator.validatePhone(phone);
        this.phone = phone;
    }

    // very simple login, just checks that the user has valid data
    public boolean login() {
        return userId > 0 && name != null && phone != null;
    }

    public void showInfo() {
        System.out.println("ID    : " + userId);
        System.out.println("Name  : " + name);
        System.out.println("Phone : " + phone);
        System.out.println("Role  : " + getRole());
    }

    // every child class must tell its own role
    public abstract String getRole();
}
