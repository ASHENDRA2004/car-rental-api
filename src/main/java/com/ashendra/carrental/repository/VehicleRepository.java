package com.ashendra.carrental.repository;

import com.ashendra.carrental.model.Vehicle;

import java.util.List;

public interface VehicleRepository extends CrudStore<Vehicle, Long> {
    List<Vehicle> findByBranchId(Long branchId);
}