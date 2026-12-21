package com.ashendra.carrental.model;

import java.time.LocalDate;

public class Rental implements Identifiable {

    private Long id;
    private Long customerId;
    private Long vehicleId;
    private LocalDate startDate;
    private LocalDate endDate;
    private int startOdometerKm;
    private Integer endOdometerKm;
    private RentalStatus status;
    private double totalPrice;
    private double excessCharge;

    public Rental(Long id, Long customerId, Long vehicleId, LocalDate startDate,
                  LocalDate endDate, int startOdometerKm, double totalPrice) {
        this.id = id;
        this.customerId = customerId;
        this.vehicleId = vehicleId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.startOdometerKm = startOdometerKm;
        this.endOdometerKm = null;
        this.status = RentalStatus.ACTIVE;
        this.totalPrice = totalPrice;
    }

    public long getDays() {
        return java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate);
    }

    public boolean overlaps(LocalDate otherStart, LocalDate otherEnd) {
        return startDate.isBefore(otherEnd) && otherStart.isBefore(endDate);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public int getStartOdometerKm() {
        return startOdometerKm;
    }

    public void setStartOdometerKm(int startOdometerKm) {
        this.startOdometerKm = startOdometerKm;
    }

    public Integer getEndOdometerKm() {
        return endOdometerKm;
    }

    public void setEndOdometerKm(Integer endOdometerKm) {
        this.endOdometerKm = endOdometerKm;
    }

    public RentalStatus getStatus() {
        return status;
    }

    public void setStatus(RentalStatus status) {
        this.status = status;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public double getExcessCharge() {
        return excessCharge;
    }

    public void setExcessCharge(double excessCharge) {
        this.excessCharge = excessCharge;
    }
}