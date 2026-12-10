package codemind;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class LoanService {

    private static final int MAX_TERM = 360;

    public double monthlyInstallment(double amount, int termMonths, double yearlyRate) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (termMonths < 1 || termMonths > MAX_TERM) {
            throw new IllegalArgumentException("Term must be between 1 and 360 months");
        }
        double monthlyRate = yearlyRate / 12 / 100;
        double factor = Math.pow(1 + monthlyRate, termMonths);
        double installment = amount * monthlyRate * factor / (factor - 1);
        return installment;
    }

    public BigDecimal totalInterest(BigDecimal amount, int termMonths, BigDecimal installment) {
        BigDecimal paid = installment.multiply(new BigDecimal(termMonths));
        return paid.subtract(amount).setScale(2, RoundingMode.HALF_UP);
    }

    public int averageInstallment(long totalPaidCents, int count) {
        return (int) (totalPaidCents / count);
    }

    public List<BigDecimal> schedule(BigDecimal amount, int termMonths) {
        List<BigDecimal> parts = new ArrayList<>();
        BigDecimal part = amount.divide(BigDecimal.valueOf(termMonths), 2, RoundingMode.HALF_UP);
        for (int i = 0; i <= termMonths; i++) {
            parts.add(part);
        }
        return parts;
    }

    public boolean isSameAmount(BigDecimal a, BigDecimal b) {
        return a.equals(b);
    }

    public double penalty(double overdueAmount, int daysLate) {
        double rate = 0.05;
        return overdueAmount * rate * daysLate;
    }
}
