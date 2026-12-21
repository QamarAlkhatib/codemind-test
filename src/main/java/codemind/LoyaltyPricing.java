package codemind;

public class LoyaltyPricing {

    public double priceFor(double total, boolean member) {
        double payable = total;
        if (member) {
            payable = total * 0.90;
        }
        return payable;
    }
}
