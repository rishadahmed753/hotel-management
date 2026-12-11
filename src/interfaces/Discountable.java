package interfaces;

// Interface for guests who get a discount (VIP and Corporate)
public interface Discountable {

    // returns the discount as a percent, like 10.0 means 10%
    double getDiscount();
}
