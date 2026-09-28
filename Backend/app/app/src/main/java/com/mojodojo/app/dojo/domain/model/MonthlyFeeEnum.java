package com.mojodojo.app.dojo.domain.model;

public enum MonthlyFeeEnum {
    ADULT(4500.0),
    CHILD(3000.0),
    ADULTDISCOUNT(4000.0),
    CHILDDISCOUNT(2500.0);

    private final double amount;
    MonthlyFeeEnum(double amount) { this.amount = amount; }
    public double getAmount() { return amount; }
}
