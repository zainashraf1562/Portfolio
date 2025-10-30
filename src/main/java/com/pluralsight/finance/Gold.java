package com.pluralsight.finance;

public class Gold extends FixedAsset {
    private double weight;

    public Gold(String name, double balance,double weight) {
        super(name, balance);
        this.weight = weight;
    }

    @Override
    public double getValue() {
        return super.getValue();
    }
}
