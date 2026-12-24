package com.ashendra.carrental.service;

import com.ashendra.carrental.model.ServiceAlert;
import com.ashendra.carrental.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceAlertService {

    private final VehicleRepository vehicleRepository;
    private final int intervalKm;
    private final int soonKm;

    public ServiceAlertService(VehicleRepository vehicleRepository,
                               @Value("${service-alert.interval-km}") int intervalKm,
                               @Value("${service-alert.soon-km}") int soonKm) {
        this.vehicleRepository = vehicleRepository;
        this.intervalKm = intervalKm;
        this.soonKm = soonKm;
    }

    public List<ServiceAlert> getAlerts() {
        return vehicleRepository.findAll().stream()
                .map(v -> new ServiceAlert(v.getId(), v.getRegistration(),
                        v.getOdometerKm(), kmUntilService(v.getOdometerKm())))
                .filter(alert -> alert.kmUntilService() <= soonKm)
                .toList();
    }

    private int kmUntilService(int odometerKm) {
        return intervalKm - (odometerKm % intervalKm);
    }
}