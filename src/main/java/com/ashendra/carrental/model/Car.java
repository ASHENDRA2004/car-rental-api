package com.ashendra.carrental.model;

public class Car extends Vehicle {

    private static final int LARGE_CAR_SEATS = 7;
    private static final double LARGE_CAR_EXTRA = 10.0;

    private int seats;

    public Car() {
    }

    public Car(Long id, String registration, String make, String model,
               Long branchId, int odometerKm, double baseDailyRate, int seats) {
        super(id, registration, make, model, branchId, odometerKm, baseDailyRate);
        this.seats = seats;
    }

    @Override
    public double dailyRate() {
        if (seats >= LARGE_CAR_SEATS) {
            return getBaseDailyRate() + LARGE_CAR_EXTRA;
        }
        return getBaseDailyRate();
    }

    @Override
    public String getType() {
        return "CAR";
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }
}