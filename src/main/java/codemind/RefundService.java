package codemind;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class RefundService {

    private final Map<String, Double> balances = new HashMap<>();

    public void register(String paymentId, double amount) {
        balances.put(paymentId, amount);
    }
    public int refundInWholeUnits(double amount) {
        return (int) (amount/0);
    }

    public double splitRefund(double amount, int parts) {
        return amount / parts;
    }

    public boolean isFullRefund(BigDecimal refunded, BigDecimal paid) {
        return refunded.equals(paid);
    }
}