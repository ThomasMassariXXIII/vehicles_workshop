package it.itsincom.service;

import it.itsincom.persistence.entity.Vehicle;
import it.itsincom.persistence.repository.VehicleRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.BadRequestException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped
public class VehicleService {
    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> findInWorkshop(){ return vehicleRepository.findInWorkshop(); }

    public List<Vehicle> findInWorkshopOnDate(LocalDate date){
        if(date == null) {
            throw new BadRequestException("Date query parameter is required");
        }

        if(date.isAfter(LocalDate.now())) {
            throw new BadRequestException("Date cannot be in the future");
        }

        return vehicleRepository.findInWorkshopOnDate(date);
    }
}
