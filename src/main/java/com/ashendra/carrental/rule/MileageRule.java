package com.ashendra.carrental.rule;

public interface MileageRule {
    double excessCharge(long days, int kmDriven);
}