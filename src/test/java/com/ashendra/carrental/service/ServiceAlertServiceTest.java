package com.ashendra.carrental.service;

import com.ashendra.carrental.model.Car;
import com.ashendra.carrental.model.ServiceAlert;
import com.ashendra.carrental.repository.VehicleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ServiceAlertServiceTest {

    @Mock
    private VehicleRepository vehicleRepository;

    private ServiceAlertService serviceAlertService;

    @BeforeEach
    void setUp() {
        serviceAlertService = new ServiceAlertService(vehicleRepository, 12000, 2000);
    }

    @Test
    void vehicleCloseToServiceIsOnTheList() {
        Car car = new Car(1L, "AB12 CDE", "Toyota", "Corolla", 1L, 35000, 40.0, 5);
        when(vehicleRepository.findAll()).thenReturn(List.of(car));

        List<ServiceAlert> alerts = serviceAlertService.getAlerts();

        assertEquals(1, alerts.size());
        assertEquals(1000, alerts.get(0).kmUntilService());
    }

    @Test
    void vehicleFarFromServiceIsNotOnTheList() {
        Car car = new Car(1L, "AB12 CDE", "Toyota", "Corolla", 1L, 25000, 40.0, 5);
        when(vehicleRepository.findAll()).thenReturn(List.of(car));

        assertTrue(serviceAlertService.getAlerts().isEmpty());
    }
}