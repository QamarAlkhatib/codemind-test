package codemind;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class RefundService {

    private final Map<String, Double> balances = new HashMap<>();

    public void register(String paymentId, double amount) {
        balances.put(paymentId, amount);
    }

    public double refund(String paymentId, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Refund must be above zero");
        }
        double left = balances.get(paymentId) - amount;
        balances.put(paymentId, left);
        return left;
    }

    public int refundInWholeUnits(double amount) {
        return (int) amount;
    }

    public double splitRefund(double amount, int parts) {
        return amount / parts;
    }

    public boolean isFullRefund(BigDecimal refunded, BigDecimal paid) {
        return refunded.equals(paid);
    }
}