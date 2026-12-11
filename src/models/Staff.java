package models;

import exceptions.InvalidSalaryException;
import utils.Validator;

// Staff class. Base class for all hotel workers.
// It adds staff id and salary on top of User.
public class Staff extends User {

    private int staffId;
    private double salary;

    @SuppressWarnings("this-escape")
    public Staff(int userId, String name, String phone, int staffId, double salary) {
        super(userId, name, phone);
        setStaffId(staffId);
        setSalary(salary); // salary is checked inside the setter
    }

    public int getStaffId() {
        return staffId;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) throws InvalidSalaryException {
        Validator.validateSalary(salary);
        this.salary = salary;
    }

    public void viewSchedule() {
        System.out.println("Schedule of " + getName() + ": Saturday to Thursday, 8 hours a day");
    }

    @Override
    public String getRole() {
        return "Staff";
    }

    @Override
    public void showInfo() {
        super.showInfo(); // user part first
        System.out.println("Staff ID: " + staffId);
        System.out.println("Salary: " + salary);
    }
}
