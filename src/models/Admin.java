package models;

// Admin class. Admin is a user (not a staff) who looks at reports of the hotel.
public class Admin extends User {

    private int adminId;

    @SuppressWarnings("this-escape")
    public Admin(int userId, String name, String phone, int adminId) {
        super(userId, name, phone);
        setAdminId(adminId);
    }

    public int getAdminId() {
        return adminId;
    }

    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }

    public void generateReports() {
        System.out.println("Admin " + getName() + " is generating the hotel reports");
    }

    @Override
    public String getRole() {
        return "Admin";
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Admin ID: " + adminId);
    }
}
