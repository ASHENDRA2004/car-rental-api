package com.ashendra.carrental.service;

import com.ashendra.carrental.model.Car;
import com.ashendra.carrental.model.Van;
import com.ashendra.carrental.model.Vehicle;
import com.ashendra.carrental.repository.BranchRepository;
import com.ashendra.carrental.repository.VehicleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VehicleServiceTest {

    @Mock
    private VehicleRepository vehicleRepository;

    @Mock
    private BranchRepository branchRepository;

    @InjectMocks
    private VehicleService vehicleService;

    @Test
    void searchReturnsOnlyVehiclesOfThatType() {
        Vehicle car = new Car(1L, "AB12 CDE", "Toyota", "Corolla", 1L, 25000, 40.0, 5);
        Vehicle van = new Van(2L, "VN12 AAA", "Ford", "Transit", 1L, 41000, 60.0, 1000);
        when(vehicleRepository.findAll()).thenReturn(List.of(car, van));

        List<Vehicle> result = vehicleService.search("van");

        assertEquals(List.of(van), result);
    }
}