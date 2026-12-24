package com.ashendra.carrental.model;

public record ServiceAlert(Long vehicleId, String registration, int odometerKm, int kmUntilService) {}