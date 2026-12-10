package codemind;

public class DiscountCalculator {

    // CM-6: take a percentage off an amount given in cents
    public long applyDiscount(long amountCents, int percent) {
        if (percent > 100) {
            return amountCents;
        }
        return amountCents - amountCents * percent / 100;
    }
}
