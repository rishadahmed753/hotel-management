package models;

// A normal guest who visits the hotel from time to time.
// We just keep how many times the guest visited.
public class RegularGuest extends Guest {

    private int visitCount;

    @SuppressWarnings("this-escape")
    public RegularGuest(int userId, String name, String phone, String idNumber, int visitCount) {
        super(userId, name, phone, idNumber);
        setVisitCount(visitCount);
    }

    public int getVisitCount() {
        return visitCount;
    }

    public void setVisitCount(int visitCount) {
        // visit count cannot be negative
        if (visitCount < 0) {
            visitCount = 0;
        }
        this.visitCount = visitCount;
    }

    // prints all bookings of this guest
    public void viewBookings() {
        Booking[] list = getBookings();
        if (list.length == 0) {
            System.out.println("No bookings yet");
            return;
        }
        for (int i = 0; i < list.length; i++) {
            System.out.println("Booking " + (i + 1) + " - status: " + list[i].getStatus());
        }
    }

    @Override
    public String getRole() {
        return "Regular Guest";
    }
}
