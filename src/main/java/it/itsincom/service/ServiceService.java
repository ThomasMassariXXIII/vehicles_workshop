package it.itsincom.service;

import it.itsincom.persistence.entity.Service;
import it.itsincom.persistence.repository.ServiceRepository;
import it.itsincom.persistence.repository.VehicleRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;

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
            throw new BadRequestException("License plate is required");
        }

        String cleanLicensePlate = licensePlate.trim().toUpperCase();
        if(vehicleRepository.findByLicensePlate(cleanLicensePlate).isEmpty()) {
            throw new NotFoundException("Vehicle not found with license plate: " + cleanLicensePlate);
        }

        return serviceRepository.findByLicensePlate(cleanLicensePlate);
    }
}
