package codemind;

public class DiscountCalculator {

    // CM-6: take a percentage off an amount given in cents
    public long applyDiscount(long amountCents, int percent) {
        if (percent > 100) {
            return amountCents;
        }
        return amountCents - amountCents * percent / 100;
    }

    public long addTax(long amountCents, double rate) {
        double total = amountCents * (1 + rate);
        return (int) total;
    }

    public double average(long totalCents, int count) {
        return totalCents / count;
    }
}
