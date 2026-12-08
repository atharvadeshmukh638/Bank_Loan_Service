package com.tka.services;
import java.math.BigDecimal;
import java.math.RoundingMode;

public final class EmiCalculator {
    private EmiCalculator() {}
    public static BigDecimal calculate(BigDecimal principal, BigDecimal annualRate, int months) {
        if (principal == null || annualRate == null || principal.signum() <= 0 || annualRate.signum() < 0 || months <= 0) {
            throw new IllegalArgumentException("Invalid loan amount, rate or tenure");
        }
        double p = principal.doubleValue();
        double r = annualRate.doubleValue() / 1200.0;
        if (r == 0) return principal.divide(BigDecimal.valueOf(months), 2, RoundingMode.HALF_UP);
        double denominator = -Math.expm1(-months * Math.log1p(r));
        return BigDecimal.valueOf(p * r / denominator).setScale(2, RoundingMode.HALF_UP);
    }
    public static BigDecimal total(BigDecimal emi, int months) {
        return emi.multiply(BigDecimal.valueOf(months)).setScale(2, RoundingMode.HALF_UP);
    }
}
