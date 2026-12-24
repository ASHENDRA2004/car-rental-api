package com.ashendra.carrental.service;

import com.ashendra.carrental.exception.BadRequestException;
import com.ashendra.carrental.exception.ConflictException;
import com.ashendra.carrental.exception.NotFoundException;
import com.ashendra.carrental.model.Vehicle;
import com.ashendra.carrental.repository.BranchRepository;
import com.ashendra.carrental.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final BranchRepository branchRepository;

    public VehicleService(VehicleRepository vehicleRepository, BranchRepository branchRepository) {
        this.vehicleRepository = vehicleRepository;
        this.branchRepository = branchRepository;
    }

    public List<Vehicle> getAll() {
        return vehicleRepository.findAll();
    }

    public List<Vehicle> search(String type) {
        return vehicleRepository.findAll().stream()
                .filter(v -> v.getType().equalsIgnoreCase(type))
                .toList();
    }

    public Vehicle getById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vehicle " + id + " not found"));
    }

    public Vehicle create(Vehicle vehicle) {
        validate(vehicle);
        checkRegistrationIsFree(vehicle.getRegistration(), null);
        vehicle.setId(null);
        return vehicleRepository.save(vehicle);
    }

    public Vehicle update(Long id, Vehicle vehicle) {
        getById(id);
        validate(vehicle);
        checkRegistrationIsFree(vehicle.getRegistration(), id);
        vehicle.setId(id);
        return vehicleRepository.save(vehicle);
    }

    public void delete(Long id) {
        getById(id);
        vehicleRepository.deleteById(id);
    }

    private void validate(Vehicle vehicle) {
        if (vehicle.getRegistration() == null || vehicle.getRegistration().isBlank()) {
            throw new BadRequestException("Registration is required");
        }
        if (vehicle.getBaseDailyRate() <= 0) {
            throw new BadRequestException("Base daily rate must be more than 0");
        }
        if (vehicle.getBranchId() == null || !branchRepository.existsById(vehicle.getBranchId())) {
            throw new NotFoundException("Branch " + vehicle.getBranchId() + " not found");
        }
    }

    private void checkRegistrationIsFree(String registration, Long currentId) {
        boolean taken = vehicleRepository.findAll().stream()
                .anyMatch(v -> v.getRegistration().equalsIgnoreCase(registration)
                        && !v.getId().equals(currentId));
        if (taken) {
            throw new ConflictException("Registration " + registration + " is already used");
        }
    }
}