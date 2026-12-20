package codemind;

public class DiscountService {

    public double applyCode(double total, String code) {
        if ("SAVE10".equals(code)) {
            return total * 0.90;
        }
        return total;
    }
}