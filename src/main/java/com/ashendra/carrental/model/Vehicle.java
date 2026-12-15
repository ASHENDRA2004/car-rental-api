package com.ashendra.carrental.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Car.class, name = "CAR"),
        @JsonSubTypes.Type(value = Van.class, name = "VAN"),
        @JsonSubTypes.Type(value = ElectricVehicle.class, name = "ELECTRIC")
})
public abstract class Vehicle implements Identifiable {

    private Long id;
    private String registration;
    private String make;
    private String model;
    private Long branchId;
    private int odometerKm;
    private double baseDailyRate;

    protected Vehicle() {
    }

    public Vehicle(Long id, String registration, String make, String model,
                   Long branchId, int odometerKm, double baseDailyRate) {
        this.id = id;
        this.registration = registration;
        this.make = make;
        this.model = model;
        this.branchId = branchId;
        this.odometerKm = odometerKm;
        this.baseDailyRate = baseDailyRate;
    }

    public abstract double dailyRate();

    public abstract String getType();

    public double calculateRentalCost(long days) {
        return dailyRate() * days;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRegistration() {
        return registration;
    }

    public void setRegistration(String registration) {
        this.registration = registration;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Long getBranchId() {
        return branchId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }

    public int getOdometerKm() {
        return odometerKm;
    }

    public void setOdometerKm(int odometerKm) {
        this.odometerKm = odometerKm;
    }

    public double getBaseDailyRate() {
        return baseDailyRate;
    }

    public void setBaseDailyRate(double baseDailyRate) {
        this.baseDailyRate = baseDailyRate;
    }
}