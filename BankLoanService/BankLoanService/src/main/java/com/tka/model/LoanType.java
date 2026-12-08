package com.tka.model;

import java.math.BigDecimal;

public enum LoanType {
    PERSONAL("Personal loan", "12.00", "10000", "2000000", 6, 60),
    HOME("Home loan", "8.50", "100000", "10000000", 12, 240),
    EDUCATION("Education loan", "9.00", "10000", "5000000", 6, 180),
    VEHICLE("Vehicle loan", "9.50", "50000", "3000000", 6, 84),
    BUSINESS("Business loan", "11.50", "50000", "5000000", 6, 120);

    private final String label;
    private final BigDecimal annualRate, minimumAmount, maximumAmount;
    private final int minMonths, maxMonths;
    LoanType(String label, String rate, String min, String max, int minMonths, int maxMonths) {
        this.label = label; this.annualRate = new BigDecimal(rate);
        this.minimumAmount = new BigDecimal(min); this.maximumAmount = new BigDecimal(max);
        this.minMonths = minMonths; this.maxMonths = maxMonths;
    }
    public String getLabel() { return label; }
    public BigDecimal getAnnualRate() { return annualRate; }
    public BigDecimal getMinimumAmount() { return minimumAmount; }
    public BigDecimal getMaximumAmount() { return maximumAmount; }
    public int getMinMonths() { return minMonths; }
    public int getMaxMonths() { return maxMonths; }
}
