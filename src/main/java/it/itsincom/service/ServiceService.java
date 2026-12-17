package it.itsincom.service;

import it.itsincom.persistence.entity.Service;
import it.itsincom.persistence.repository.ServiceRepository;
import it.itsincom.persistence.repository.VehicleRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Collections;
import java.util.List;

@ApplicationScoped
public class ServiceService {
    private final ServiceRepository serviceRepository;
    private final VehicleRepository vehicleRepository;

    public ServiceService(ServiceRepository serviceRepository, VehicleRepository vehicleRepository) {
        this.serviceRepository = serviceRepository;
        this.vehicleRepository = vehicleRepository;
    }

    public List<Service> findVehicleHistory(String licensePlate) {
        if(licensePlate == null || licensePlate.isBlank()) {
            return Collections.emptyList();
        }

        String cleanLicensePlate = licensePlate.trim().toUpperCase();
        if(vehicleRepository.findByLicensePlate(cleanLicensePlate).isEmpty()) {
            return Collections.emptyList();
        }

        return serviceRepository.findByLicensePlate(cleanLicensePlate);
    }
}
