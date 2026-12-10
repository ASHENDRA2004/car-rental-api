package com.ashendra.carrental.repository;

import com.ashendra.carrental.model.Car;
import com.ashendra.carrental.model.ElectricVehicle;
import com.ashendra.carrental.model.Van;
import com.ashendra.carrental.model.Vehicle;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class InMemoryVehicleRepository extends InMemoryCrudStore<Vehicle> implements VehicleRepository {

    public InMemoryVehicleRepository() {
        save(new Car(1L, "AB12 CDE", "Toyota", "Corolla", 1L, 25000, 40.0, 5));
        save(new Car(2L, "CD34 EFG", "Ford", "Galaxy", 2L, 41000, 45.0, 7));
        save(new Van(3L, "EF56 GHI", "Ford", "Transit", 1L, 60000, 55.0, 1200));
        save(new Van(4L, "GH78 IJK", "Mercedes", "Sprinter", 3L, 35000, 60.0, 1500));
        save(new ElectricVehicle(5L, "IJ90 KLM", "Tesla", "Model 3", 4L, 15000, 50.0, 500));
        save(new ElectricVehicle(6L, "KL11 MNO", "Nissan", "Leaf", 5L, 22000, 38.0, 270));
    }

    @Override
    public List<Vehicle> findByBranchId(Long branchId) {
        return findAll().stream()
                .filter(vehicle -> vehicle.getBranchId().equals(branchId))
                .toList();
    }
}