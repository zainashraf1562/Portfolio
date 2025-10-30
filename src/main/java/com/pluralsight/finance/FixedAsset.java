package com.pluralsight.finance;

public class FixedAsset implements IValuable {
    private String name;
    private double balance;

    public FixedAsset(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    @Override
    public double getValue() {
        return 0;
    }
}
