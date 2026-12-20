package codemind;

public class DiscountService {

    public double applyDiscount(double total, boolean member) {
        double discounted = total;
        if (member) {
            discounted = total * 0.90;
        }
        return discounted;
    }
}
