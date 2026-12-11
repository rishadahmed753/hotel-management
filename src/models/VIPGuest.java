package models;

import interfaces.Discountable;

// A VIP guest. The higher the vip level, the more discount.
public class VIPGuest extends Guest implements Discountable {

    private int vipLevel;

    @SuppressWarnings("this-escape")
    public VIPGuest(int userId, String name, String phone, String idNumber, int vipLevel) {
        super(userId, name, phone, idNumber);
        setVipLevel(vipLevel);
    }

    public int getVipLevel() {
        return vipLevel;
    }

    public void setVipLevel(int vipLevel) {
        // level is between 1 and 5
        if (vipLevel < 1) {
            vipLevel = 1;
        } else if (vipLevel > 5) {
            vipLevel = 5;
        }
        this.vipLevel = vipLevel;
    }

    // 5% for each level, max 25%
    @Override
    public double getDiscount() {
        double discount = vipLevel * 5.0;
        if (discount > 25.0) {
            discount = 25.0;
        }
        return discount;
    }

    @Override
    public String getRole() {
        return "VIP Guest";
    }
}
