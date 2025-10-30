package com.pluralsight.finance;

public class Jewelry extends FixedAsset {
    private double karat;

    public Jewelry(String name, double balance, double karat) {
        super(name, balance);
        this.karat = karat;
    }

    @Override
    public double getValue() {
        return super.getValue();
    }
}
