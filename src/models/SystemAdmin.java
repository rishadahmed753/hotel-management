package models;

// SystemAdmin class. Special admin who controls the system and passwords.
// Access level shows how much power this admin has.
public class SystemAdmin extends Admin {

    private int accessLevel;

    @SuppressWarnings("this-escape")
    public SystemAdmin(int userId, String name, String phone, int adminId, int accessLevel) {
        super(userId, name, phone, adminId);
        setAccessLevel(accessLevel);
    }

    public int getAccessLevel() {
        return accessLevel;
    }

    public void setAccessLevel(int accessLevel) {
        this.accessLevel = accessLevel;
    }

    public void resetPassword() {
        System.out.println("Password reset done by system admin " + getName());
    }

    @Override
    public String getRole() {
        return "System Admin";
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Access level: " + accessLevel);
    }
}
