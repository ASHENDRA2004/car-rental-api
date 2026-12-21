package com.ashendra.carrental.rule;

public class UnlimitedMileageRule implements MileageRule {

    @Override
    public double excessCharge(long days, int kmDriven) {
        return 0;
    }
}