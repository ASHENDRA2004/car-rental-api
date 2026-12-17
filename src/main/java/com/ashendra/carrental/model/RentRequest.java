package com.ashendra.carrental.model;

import java.time.LocalDate;

public record RentRequest(Long customerId, Long vehicleId, LocalDate startDate, LocalDate endDate) {
}