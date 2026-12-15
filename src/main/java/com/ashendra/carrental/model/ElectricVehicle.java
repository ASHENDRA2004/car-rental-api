package com.ashendra.carrental.model;

public class ElectricVehicle extends Vehicle {

    private static final double CHARGING_FEE = 8.0;

    private int batteryRangeKm;

    public ElectricVehicle() {
    }

    public ElectricVehicle(Long id, String registration, String make, String model,
                           Long branchId, int odometerKm, double baseDailyRate, int batteryRangeKm) {
        super(id, registration, make, model, branchId, odometerKm, baseDailyRate);
        this.batteryRangeKm = batteryRangeKm;
    }

    @Override
    public double dailyRate() {
        return getBaseDailyRate() + CHARGING_FEE;
    }

    @Override
    public String getType() {
        return "ELECTRIC";
    }

    public int getBatteryRangeKm() {
        return batteryRangeKm;
    }

    public void setBatteryRangeKm(int batteryRangeKm) {
        this.batteryRangeKm = batteryRangeKm;
    }
}