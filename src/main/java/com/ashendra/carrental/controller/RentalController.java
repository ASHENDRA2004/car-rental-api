package com.ashendra.carrental.controller;

import com.ashendra.carrental.model.RentRequest;
import com.ashendra.carrental.model.Rental;
import com.ashendra.carrental.model.RentalSummary;
import com.ashendra.carrental.model.ReturnRequest;
import com.ashendra.carrental.service.RentalService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rentals")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @Operation(summary = "Get all rentals")
    @GetMapping
    public List<Rental> getAll() {
        return rentalService.getAll();
    }

    @Operation(summary = "Get a summary of all rentals")
    @GetMapping("/summary")
    public RentalSummary getSummary() {
        return rentalService.getSummary();
    }

    @Operation(summary = "Get a rental by id")
    @GetMapping("/{id}")
    public Rental getById(@PathVariable Long id) {
        return rentalService.getById(id);
    }

    @Operation(summary = "Rent a vehicle for a date range")
    @PostMapping
    public ResponseEntity<Rental> rent(@RequestBody RentRequest request) {
        Rental rental = rentalService.rent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(rental);
    }

    @Operation(summary = "Return a rented vehicle")
    @PutMapping("/{id}/return")
    public Rental returnVehicle(@PathVariable Long id, @RequestBody ReturnRequest request) {
        return rentalService.returnVehicle(id, request);
    }
}