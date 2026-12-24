package com.ashendra.carrental.controller;

import com.ashendra.carrental.model.ServiceAlert;
import com.ashendra.carrental.model.Vehicle;
import com.ashendra.carrental.service.ServiceAlertService;
import com.ashendra.carrental.service.VehicleService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;
    private final ServiceAlertService serviceAlertService;

    public VehicleController(VehicleService vehicleService, ServiceAlertService serviceAlertService) {
        this.vehicleService = vehicleService;
        this.serviceAlertService = serviceAlertService;
    }

    @Operation(summary = "Get all vehicles, or search by type (CAR, VAN or ELECTRIC)")
    @GetMapping
    public List<Vehicle> getAll(@RequestParam(required = false) String type) {
        if (type == null) {
            return vehicleService.getAll();
        }
        return vehicleService.search(type);
    }

    @Operation(summary = "Get vehicles that need a service soon")
    @GetMapping("/service-alerts")
    public List<ServiceAlert> getServiceAlerts() {
        return serviceAlertService.getAlerts();
    }

    @Operation(summary = "Get a vehicle by id")
    @GetMapping("/{id}")
    public Vehicle getById(@PathVariable Long id) {
        return vehicleService.getById(id);
    }

    @Operation(summary = "Create a new vehicle (type: CAR, VAN or ELECTRIC)")
    @PostMapping
    public ResponseEntity<Vehicle> create(@RequestBody Vehicle vehicle) {
        Vehicle saved = vehicleService.create(vehicle);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @Operation(summary = "Update a vehicle")
    @PutMapping("/{id}")
    public Vehicle update(@PathVariable Long id, @RequestBody Vehicle vehicle) {
        return vehicleService.update(id, vehicle);
    }

    @Operation(summary = "Delete a vehicle")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        vehicleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}