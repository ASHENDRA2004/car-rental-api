package com.ashendra.carrental.repository;

import com.ashendra.carrental.model.Rental;
import com.ashendra.carrental.model.RentalStatus;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class InMemoryRentalRepository extends InMemoryCrudStore<Rental> implements RentalRepository {

    public InMemoryRentalRepository() {
        Rental first = new Rental(1L, 1L, 1L, LocalDate.of(2026, 11, 2), LocalDate.of(2026, 11, 5), 24500, 120.0);
        first.setEndOdometerKm(24900);
        first.setStatus(RentalStatus.RETURNED);
        save(first);

        Rental second = new Rental(2L, 2L, 3L, LocalDate.of(2026, 11, 10), LocalDate.of(2026, 11, 12), 59500, 130.0);
        second.setEndOdometerKm(59800);
        second.setStatus(RentalStatus.RETURNED);
        save(second);

        save(new Rental(3L, 1L, 5L, LocalDate.of(2027, 1, 10), LocalDate.of(2027, 1, 13), 15000, 174.0));
        save(new Rental(4L, 3L, 2L, LocalDate.of(2027, 1, 5), LocalDate.of(2027, 1, 8), 41000, 165.0));
        save(new Rental(5L, 4L, 4L, LocalDate.of(2027, 1, 15), LocalDate.of(2027, 1, 17), 35000, 150.0));
    }

    @Override
    public List<Rental> findByCustomerId(Long customerId) {
        return findAll().stream()
                .filter(rental -> rental.getCustomerId().equals(customerId))
                .toList();
    }

    @Override
    public List<Rental> findByVehicleId(Long vehicleId) {
        return findAll().stream()
                .filter(rental -> rental.getVehicleId().equals(vehicleId))
                .toList();
    }
}