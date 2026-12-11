package models;

// Driver class. Drives the hotel car and picks up the guests.
public class Driver extends Staff {

    private String vehicleNo;

    @SuppressWarnings("this-escape")
    public Driver(int userId, String name, String phone, int staffId, double salary,
                  String vehicleNo) {
        super(userId, name, phone, staffId, salary);
        setVehicleNo(vehicleNo);
    }

    public String getVehicleNo() {
        return vehicleNo;
    }

    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo;
    }

    public void pickGuest() {
        System.out.println(getName() + " is going to pick the guest with vehicle " + vehicleNo);
    }

    @Override
    public String getRole() {
        return "Driver";
    }
}
