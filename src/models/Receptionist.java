package models;

import exceptions.BookingException;

// Receptionist class. Works at the front desk and checks in the guests.
public class Receptionist extends Staff {

    private String shift;

    @SuppressWarnings("this-escape")
    public Receptionist(int userId, String name, String phone, int staffId, double salary,
                        String shift) {
        super(userId, name, phone, staffId, salary);
        setShift(shift);
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    // check in is not possible if the receptionist is off duty
    public void checkIn() throws BookingException {
        if (shift == null || shift.trim().isEmpty() || shift.equalsIgnoreCase("Off")) {
            throw new BookingException(getName() + " is off duty, cannot do check-in");
        }
        System.out.println(getName() + " checked in the guest at the " + shift + " shift");
    }

    @Override
    public String getRole() {
        return "Receptionist";
    }
}
