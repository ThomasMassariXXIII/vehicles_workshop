package it.itsincom.service;

import it.itsincom.persistence.entity.Vehicle;
import it.itsincom.persistence.repository.VehicleRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class VehicleService {
    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> findInWorkshop(){ return vehicleRepository.findInWorkshop(); }
}
