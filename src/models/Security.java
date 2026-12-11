package models;

// Security class. Guards one gate and checks the visitors.
public class Security extends Staff {

    private int gateNo;

    @SuppressWarnings("this-escape")
    public Security(int userId, String name, String phone, int staffId, double salary,
                    int gateNo) {
        super(userId, name, phone, staffId, salary);
        setGateNo(gateNo);
    }

    public int getGateNo() {
        return gateNo;
    }

    public void setGateNo(int gateNo) {
        this.gateNo = gateNo;
    }

    public void checkVisitor() {
        System.out.println(getName() + " is checking visitors at gate " + gateNo);
    }

    @Override
    public String getRole() {
        return "Security";
    }
}
