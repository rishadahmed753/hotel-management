package models;

import interfaces.Discountable;

// A guest who comes from a company. Gets a fixed corporate discount
// and a bulk rate when the company books many rooms.
public class CorporateGuest extends Guest implements Discountable {

    private static final double CORPORATE_DISCOUNT = 15.0;
    private static final double BULK_RATE = 0.90;

    private String company;

    @SuppressWarnings("this-escape")
    public CorporateGuest(int userId, String name, String phone, String idNumber, String company) {
        super(userId, name, phone, idNumber);
        setCompany(company);
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        if (company == null || company.trim().isEmpty()) {
            this.company = "Unknown";
        } else {
            this.company = company.trim();
        }
    }

    // multiply the total with this for bulk booking (0.90 = 10% less)
    public double getBulkRate() {
        return BULK_RATE;
    }

    // fixed 15% for every corporate guest
    @Override
    public double getDiscount() {
        return CORPORATE_DISCOUNT;
    }

    @Override
    public String getRole() {
        return "Corporate Guest";
    }
}
