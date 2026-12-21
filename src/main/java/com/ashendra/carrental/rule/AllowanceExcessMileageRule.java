package com.ashendra.carrental.rule;

public class AllowanceExcessMileageRule implements MileageRule {

    private final int dailyAllowanceKm;
    private final double excessPerKm;

    public AllowanceExcessMileageRule(int dailyAllowanceKm, double excessPerKm) {
        this.dailyAllowanceKm = dailyAllowanceKm;
        this.excessPerKm = excessPerKm;
    }

    @Override
    public double excessCharge(long days, int kmDriven) {
        long allowedKm = days * dailyAllowanceKm;
        long extraKm = Math.max(0, kmDriven - allowedKm);
        return extraKm * excessPerKm;
    }
}