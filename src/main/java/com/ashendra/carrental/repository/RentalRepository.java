package com.ashendra.carrental.repository;

import com.ashendra.carrental.model.Rental;

import java.util.List;

public interface RentalRepository extends CrudStore<Rental, Long> {
    List<Rental> findByCustomerId(Long customerId);
    List<Rental> findByVehicleId(Long vehicleId);
}