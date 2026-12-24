package com.ashendra.carrental.service;

import com.ashendra.carrental.exception.BadRequestException;
import com.ashendra.carrental.exception.ConflictException;
import com.ashendra.carrental.exception.NotFoundException;
import com.ashendra.carrental.model.RentRequest;
import com.ashendra.carrental.model.Rental;
import com.ashendra.carrental.model.RentalStatus;
import com.ashendra.carrental.model.RentalSummary;
import com.ashendra.carrental.model.ReturnRequest;
import com.ashendra.carrental.model.Vehicle;
import com.ashendra.carrental.repository.CustomerRepository;
import com.ashendra.carrental.repository.RentalRepository;
import com.ashendra.carrental.repository.VehicleRepository;
import com.ashendra.carrental.rule.MileageRule;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private final Clock clock;
    private final MileageRule mileageRule;

    public RentalService(RentalRepository rentalRepository, CustomerRepository customerRepository,
                         VehicleRepository vehicleRepository, Clock clock, MileageRule mileageRule) {
        this.rentalRepository = rentalRepository;
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
        this.clock = clock;
        this.mileageRule = mileageRule;
    }

    public List<Rental> getAll() {
        return rentalRepository.findAll();
    }

    public Rental getById(Long id) {
        return rentalRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Rental " + id + " not found"));
    }

    public List<Rental> getByCustomer(Long customerId) {
        if (!customerRepository.existsById(customerId)) {
            throw new NotFoundException("Customer " + customerId + " not found");
        }
        return rentalRepository.findByCustomerId(customerId);
    }

    public RentalSummary getSummary() {
        List<Rental> rentals = rentalRepository.findAll();
        long active = rentals.stream()
                .filter(r -> r.getStatus() == RentalStatus.ACTIVE)
                .count();
        double income = rentals.stream()
                .mapToDouble(Rental::getTotalPrice)
                .sum();
        double excess = rentals.stream()
                .mapToDouble(Rental::getExcessCharge)
                .sum();
        return new RentalSummary(rentals.size(), active, rentals.size() - active, income, excess);
    }

    public Rental rent(RentRequest request) {
        if (request.customerId() == null || request.vehicleId() == null
                || request.startDate() == null || request.endDate() == null) {
            throw new BadRequestException("customerId, vehicleId, startDate and endDate are required");
        }
        if (!customerRepository.existsById(request.customerId())) {
            throw new NotFoundException("Customer " + request.customerId() + " not found");
        }
        Vehicle vehicle = vehicleRepository.findById(request.vehicleId())
                .orElseThrow(() -> new NotFoundException("Vehicle " + request.vehicleId() + " not found"));

        if (!request.endDate().isAfter(request.startDate())) {
            throw new BadRequestException("Return date must be after the start date");
        }
        if (request.startDate().isBefore(LocalDate.now(clock))) {
            throw new BadRequestException("Start date cannot be in the past");
        }

        boolean overlaps = rentalRepository.findByVehicleId(vehicle.getId()).stream()
                .filter(r -> r.getStatus() == RentalStatus.ACTIVE)
                .anyMatch(r -> r.overlaps(request.startDate(), request.endDate()));
        if (overlaps) {
            throw new ConflictException("Vehicle " + vehicle.getId() + " is already rented for these dates");
        }

        Rental rental = new Rental(null, request.customerId(), vehicle.getId(),
                request.startDate(), request.endDate(), vehicle.getOdometerKm(), 0);
        rental.setTotalPrice(vehicle.calculateRentalCost(rental.getDays()));
        return rentalRepository.save(rental);
    }

    public Rental returnVehicle(Long id, ReturnRequest request) {
        Rental rental = getById(id);
        if (rental.getStatus() == RentalStatus.RETURNED) {
            throw new ConflictException("Rental " + id + " is already returned");
        }
        if (request == null || request.endOdometerKm() == null) {
            throw new BadRequestException("endOdometerKm is required");
        }
        if (request.endOdometerKm() < rental.getStartOdometerKm()) {
            throw new BadRequestException("End odometer cannot be lower than the start odometer ("
                    + rental.getStartOdometerKm() + " km)");
        }

        int kmDriven = request.endOdometerKm() - rental.getStartOdometerKm();
        double excess = mileageRule.excessCharge(rental.getDays(), kmDriven);
        rental.setExcessCharge(excess);
        rental.setTotalPrice(rental.getTotalPrice() + excess);
        rental.setEndOdometerKm(request.endOdometerKm());
        rental.setStatus(RentalStatus.RETURNED);

        vehicleRepository.findById(rental.getVehicleId()).ifPresent(vehicle -> {
            vehicle.setOdometerKm(request.endOdometerKm());
            vehicleRepository.save(vehicle);
        });

        return rentalRepository.save(rental);
    }
}