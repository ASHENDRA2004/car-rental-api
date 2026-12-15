package com.ashendra.carrental.model;

public class Van extends Vehicle {

    private static final double KG_PER_STEP = 500.0;
    private static final double EXTRA_PER_STEP = 5.0;

    private double loadCapacityKg;

    public Van() {
    }

    public Van(Long id, String registration, String make, String model,
               Long branchId, int odometerKm, double baseDailyRate, double loadCapacityKg) {
        super(id, registration, make, model, branchId, odometerKm, baseDailyRate);
        this.loadCapacityKg = loadCapacityKg;
    }

    @Override
    public double dailyRate() {
        int steps = (int) (loadCapacityKg / KG_PER_STEP);
        return getBaseDailyRate() + steps * EXTRA_PER_STEP;
    }

    @Override
    public String getType() {
        return "VAN";
    }

    public double getLoadCapacityKg() {
        return loadCapacityKg;
    }

    public void setLoadCapacityKg(double loadCapacityKg) {
        this.loadCapacityKg = loadCapacityKg;
    }
}