package models;

// Housekeeper class. Cleans the rooms of one floor.
public class Housekeeper extends Staff {

    private int floorNo;

    @SuppressWarnings("this-escape")
    public Housekeeper(int userId, String name, String phone, int staffId, double salary,
                       int floorNo) {
        super(userId, name, phone, staffId, salary);
        setFloorNo(floorNo);
    }

    public int getFloorNo() {
        return floorNo;
    }

    public void setFloorNo(int floorNo) {
        this.floorNo = floorNo;
    }

    public void cleanRoom() {
        System.out.println(getName() + " is cleaning the rooms on floor " + floorNo);
    }

    @Override
    public String getRole() {
        return "Housekeeper";
    }
}
