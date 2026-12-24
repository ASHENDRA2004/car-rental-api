package com.ashendra.carrental.service;

import com.ashendra.carrental.exception.BadRequestException;
import com.ashendra.carrental.exception.ConflictException;
import com.ashendra.carrental.exception.NotFoundException;
import com.ashendra.carrental.model.Car;
import com.ashendra.carrental.model.RentRequest;
import com.ashendra.carrental.model.Rental;
import com.ashendra.carrental.model.RentalStatus;
import com.ashendra.carrental.model.RentalSummary;
import com.ashendra.carrental.model.ReturnRequest;
import com.ashendra.carrental.repository.CustomerRepository;
import com.ashendra.carrental.repository.RentalRepository;
import com.ashendra.carrental.repository.VehicleRepository;
import com.ashendra.carrental.rule.AllowanceExcessMileageRule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RentalServiceTest {

    @Mock
    private RentalRepository rentalRepository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private VehicleRepository vehicleRepository;

    private RentalService rentalService;

    private final Car car = new Car(1L, "AB12 CDE", "Toyota", "Corolla", 1L, 25000, 40.0, 5);

    @BeforeEach
    void setUp() {
        Clock fixedClock = Clock.fixed(Instant.parse("2027-01-01T10:00:00Z"), ZoneId.of("UTC"));
        rentalService = new RentalService(rentalRepository, customerRepository, vehicleRepository, fixedClock,
                new AllowanceExcessMileageRule(200, 0.30));
    }

    @Test
    void rentSavesRentalWithCorrectPrice() {
        when(customerRepository.existsById(1L)).thenReturn(true);
        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(car));
        when(rentalRepository.findByVehicleId(1L)).thenReturn(List.of());
        when(rentalRepository.save(any(Rental.class))).thenAnswer(call -> call.getArgument(0));

        Rental rental = rentalService.rent(new RentRequest(1L, 1L,
                LocalDate.of(2027, 1, 5), LocalDate.of(2027, 1, 8)));

        assertEquals(120.0, rental.getTotalPrice());
        assertEquals(25000, rental.getStartOdometerKm());
    }

    @Test
    void rentThrowsBadRequestWhenReturnDateIsNotAfterStartDate() {
        when(customerRepository.existsById(1L)).thenReturn(true);
        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(car));

        assertThrows(BadRequestException.class, () -> rentalService.rent(new RentRequest(1L, 1L,
                LocalDate.of(2027, 1, 8), LocalDate.of(2027, 1, 8))));
        verify(rentalRepository, never()).save(any());
    }

    @Test
    void rentThrowsConflictWhenDatesOverlap() {
        Rental existing = new Rental(9L, 2L, 1L,
                LocalDate.of(2027, 1, 6), LocalDate.of(2027, 1, 10), 25000, 160.0);
        when(customerRepository.existsById(1L)).thenReturn(true);
        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(car));
        when(rentalRepository.findByVehicleId(1L)).thenReturn(List.of(existing));

        assertThrows(ConflictException.class, () -> rentalService.rent(new RentRequest(1L, 1L,
                LocalDate.of(2027, 1, 5), LocalDate.of(2027, 1, 8))));
        verify(rentalRepository, never()).save(any());
    }

    @Test
    void rentThrowsNotFoundWhenVehicleDoesNotExist() {
        when(customerRepository.existsById(1L)).thenReturn(true);
        when(vehicleRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> rentalService.rent(new RentRequest(1L, 99L,
                LocalDate.of(2027, 1, 5), LocalDate.of(2027, 1, 8))));
    }

    @Test
    void rentThrowsBadRequestWhenStartDateIsInThePast() {
        when(customerRepository.existsById(1L)).thenReturn(true);
        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(car));

        assertThrows(BadRequestException.class, () -> rentalService.rent(new RentRequest(1L, 1L,
                LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 22))));
    }

    @Test
    void returnVehicleMarksRentalReturnedAndUpdatesOdometer() {
        Rental rental = new Rental(3L, 1L, 1L,
                LocalDate.of(2027, 1, 5), LocalDate.of(2027, 1, 8), 25000, 120.0);
        when(rentalRepository.findById(3L)).thenReturn(Optional.of(rental));
        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(car));
        when(rentalRepository.save(any(Rental.class))).thenAnswer(call -> call.getArgument(0));

        Rental returned = rentalService.returnVehicle(3L, new ReturnRequest(25400));

        assertEquals(RentalStatus.RETURNED, returned.getStatus());
        assertEquals(25400, returned.getEndOdometerKm());
        assertEquals(25400, car.getOdometerKm());
    }

    @Test
    void returnVehicleThrowsConflictWhenAlreadyReturned() {
        Rental rental = new Rental(3L, 1L, 1L,
                LocalDate.of(2027, 1, 5), LocalDate.of(2027, 1, 8), 25000, 120.0);
        rental.setStatus(RentalStatus.RETURNED);
        when(rentalRepository.findById(3L)).thenReturn(Optional.of(rental));

        assertThrows(ConflictException.class, () -> rentalService.returnVehicle(3L, new ReturnRequest(25400)));
    }

    @Test
    void returnVehicleThrowsBadRequestWhenEndOdometerIsLowerThanStart() {
        Rental rental = new Rental(3L, 1L, 1L,
                LocalDate.of(2027, 1, 5), LocalDate.of(2027, 1, 8), 25000, 120.0);
        when(rentalRepository.findById(3L)).thenReturn(Optional.of(rental));

        assertThrows(BadRequestException.class, () -> rentalService.returnVehicle(3L, new ReturnRequest(24000)));
        verify(rentalRepository, never()).save(any());
    }

    @Test
    void returnVehicleAddsExcessChargeWhenOverAllowance() {
        Rental rental = new Rental(3L, 1L, 1L,
                LocalDate.of(2027, 1, 5), LocalDate.of(2027, 1, 8), 25000, 120.0);
        when(rentalRepository.findById(3L)).thenReturn(Optional.of(rental));
        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(car));
        when(rentalRepository.save(any(Rental.class))).thenAnswer(call -> call.getArgument(0));

        Rental returned = rentalService.returnVehicle(3L, new ReturnRequest(25750));

        assertEquals(45.0, returned.getExcessCharge(), 0.001);
        assertEquals(165.0, returned.getTotalPrice(), 0.001);
    }

    @Test
    void getSummaryAddsUpAllRentals() {
        Rental active = new Rental(1L, 1L, 1L,
                LocalDate.of(2027, 1, 5), LocalDate.of(2027, 1, 8), 25000, 120.0);
        Rental returned = new Rental(2L, 2L, 1L,
                LocalDate.of(2027, 1, 10), LocalDate.of(2027, 1, 13), 25000, 165.0);
        returned.setStatus(RentalStatus.RETURNED);
        returned.setExcessCharge(45.0);
        when(rentalRepository.findAll()).thenReturn(List.of(active, returned));

        RentalSummary summary = rentalService.getSummary();

        assertEquals(2, summary.totalRentals());
        assertEquals(1, summary.activeRentals());
        assertEquals(1, summary.returnedRentals());
        assertEquals(285.0, summary.totalIncome(), 0.001);
        assertEquals(45.0, summary.totalExcessCharges(), 0.001);
    }
}
