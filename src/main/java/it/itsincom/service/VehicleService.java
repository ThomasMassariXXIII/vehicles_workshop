package it.itsincom.service;

import it.itsincom.persistence.entity.Owner;
import it.itsincom.persistence.entity.Vehicle;
import it.itsincom.persistence.repository.OwnerRepository;
import it.itsincom.persistence.repository.VehicleRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class VehicleService {
    private final VehicleRepository vehicleRepository;
    private final OwnerRepository ownerRepository;

    public VehicleService(VehicleRepository vehicleRepository, OwnerRepository ownerRepository) {
        this.vehicleRepository = vehicleRepository;
        this.ownerRepository = ownerRepository;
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

    @Transactional
    public Vehicle create(String licensePlate, String brand, String model, String ownerTaxCode){
        if (licensePlate == null || licensePlate.isBlank()) {
            throw new BadRequestException("License plate is required");
        }
        if (brand == null || brand.isBlank()) {
            throw new BadRequestException("Brand is required");
        }
        if (model == null || model.isBlank()) {
            throw new BadRequestException("Model is required");
        }
        if (ownerTaxCode == null || ownerTaxCode.isBlank()) {
            throw new BadRequestException("Owner tax code is required");
        }

        String cleanPlate = licensePlate.trim().toUpperCase();
        String cleanTaxCode = ownerTaxCode.trim().toUpperCase();

        if (vehicleRepository.findByLicensePlate(cleanPlate).isPresent()) {
            throw new BadRequestException("Vehicle already exists with license plate: " + cleanPlate);
        }

        /**
         * Check if the owner exists.
         * If not it doesn't create a new one, it throws directly a bad request exception
         */
        Optional<Owner> optionalOwner = ownerRepository.findByTaxCode(cleanTaxCode);
        if(optionalOwner.isEmpty()){
            throw new BadRequestException("Owner does not exist with Tax Code: " + cleanTaxCode);
        }

        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate(cleanPlate);
        vehicle.setBrand(brand.trim());
        vehicle.setModel(model.trim());
        vehicle.setOwner(optionalOwner.get());

        vehicleRepository.persist(vehicle);
        return vehicle;
    }
}
