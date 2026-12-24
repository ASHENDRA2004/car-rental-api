package com.ashendra.carrental.model;

public record RentalSummary(long totalRentals, long activeRentals, long returnedRentals,
                            double totalIncome, double totalExcessCharges) {}