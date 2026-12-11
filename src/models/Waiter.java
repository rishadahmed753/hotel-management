package models;

// Waiter class. Takes food orders from the guests at a table.
public class Waiter extends Staff {

    private int tableNo;

    @SuppressWarnings("this-escape")
    public Waiter(int userId, String name, String phone, int staffId, double salary,
                  int tableNo) {
        super(userId, name, phone, staffId, salary);
        setTableNo(tableNo);
    }

    public int getTableNo() {
        return tableNo;
    }

    public void setTableNo(int tableNo) {
        this.tableNo = tableNo;
    }

    public void takeOrder() {
        System.out.println(getName() + " is taking the order at table " + tableNo);
    }

    @Override
    public String getRole() {
        return "Waiter";
    }
}
