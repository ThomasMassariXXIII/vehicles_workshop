package it.itsincom.service;

import it.itsincom.persistence.entity.Owner;
import it.itsincom.persistence.entity.Service;
import it.itsincom.persistence.entity.Vehicle;
import it.itsincom.persistence.repository.ServiceRepository;
import it.itsincom.persistence.repository.VehicleRepository;
import it.itsincom.service.export.ServiceExcelExporter;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ServiceService {
    private final ServiceRepository serviceRepository;
    private final VehicleRepository vehicleRepository;
    private final VehicleService vehicleService;
    private final ServiceExcelExporter serviceExcelExporter;

    public ServiceService(ServiceRepository serviceRepository, VehicleRepository vehicleRepository, VehicleService vehicleService, ServiceExcelExporter serviceExcelExporter) {
        this.serviceRepository = serviceRepository;
        this.vehicleRepository = vehicleRepository;
        this.vehicleService = vehicleService;
        this.serviceExcelExporter = serviceExcelExporter;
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

    @Transactional
    public Service receiveVehicle(String licensePlate, String brand, String model, String ownerTaxCode){
        if (licensePlate == null || licensePlate.isBlank()) {
            throw new BadRequestException("License plate is required");
        }

        String cleanPlate = licensePlate.trim().toUpperCase();

        // Check if the vehicle exists, if not create a new one
        Optional<Vehicle> optionalVehicle = vehicleRepository.findByLicensePlate(cleanPlate);
        Vehicle vehicle = (optionalVehicle.isEmpty()) ?
                vehicleService.create(cleanPlate, brand, model, ownerTaxCode) :
                optionalVehicle.get();

        if (serviceRepository.hasOpenService(vehicle.getId())) {
            throw new BadRequestException("Vehicle already has an open service: " + cleanPlate);
        }

        Service service = new Service();
        service.setVehicle(vehicle);
        service.setStatus("ARRIVATO");
        service.setArrivedAt(LocalDateTime.now());

        serviceRepository.persist(service);
        return service;
    }

    @Transactional
    public Service nextStatus(Integer serviceId) {
        Service service = serviceRepository.findById(serviceId);
        if(service == null) {
            throw new NotFoundException("Service not found with ID: " + serviceId);
        }

        if(service.getStatus().equals("RITIRATO")) {
            throw new BadRequestException("Service is already delivered: " + serviceId);
        }

        switch (service.getStatus()) {
            case "ARRIVATO":
                service.setStatus("ACCETTATO");
                break;
            case "ACCETTATO":
                service.setStatus("IN LAVORAZIONE");
                service.setStartedAt(LocalDateTime.now());
                break;
            case "IN LAVORAZIONE":
                service.setStatus("PRONTO");
                service.setFinishedAt(LocalDateTime.now());
                break;
            case "PRONTO":
                service.setStatus("RITIRATO");
                service.setDeliveredAt(LocalDateTime.now());
                break;
        }
        return service;
    }

    @Transactional
    public byte[] exportPresentVehicles() {
        List<Service> services = serviceRepository.findCurrentlyPresent();
        return serviceExcelExporter.exportPresentVehicles(services);
    }
}
