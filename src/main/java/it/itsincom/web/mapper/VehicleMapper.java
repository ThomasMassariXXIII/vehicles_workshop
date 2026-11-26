package it.itsincom.web.mapper;

import it.itsincom.persistence.entity.Owner;
import it.itsincom.persistence.entity.Service;
import it.itsincom.persistence.entity.Vehicle;
import it.itsincom.web.model.VehicleDTO;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class VehicleMapper {
    public VehicleDTO toDTO(Vehicle vehicle) {
        VehicleDTO.OwnerDTO ownerDTO = new VehicleDTO.OwnerDTO();
        Owner owner = vehicle.getOwner();

        ownerDTO.setId(owner.getId());
        ownerDTO.setFirstName(owner.getFirstName());
        ownerDTO.setLastName(owner.getLastName());
        ownerDTO.setTaxCode(owner.getTaxCode());

        List<VehicleDTO.ServiceDTO> serviceDTOS = new ArrayList<>();
        for (Service service : vehicle.getServices()) {
            VehicleDTO.ServiceDTO serviceDTO = new VehicleDTO.ServiceDTO();

            serviceDTO.setId(service.getId());
            serviceDTO.setStatus(service.getStatus());
            serviceDTO.setArrivedAt(service.getArrivedAt());
            serviceDTO.setStartedAt(service.getStartedAt());
            serviceDTO.setFinishedAt(service.getFinishedAt());
            serviceDTO.setDeliveredAt(service.getDeliveredAt());
            serviceDTOS.add(serviceDTO);
        }

        VehicleDTO vehicleDTO = new VehicleDTO();
        vehicleDTO.setId(vehicle.getId());
        vehicleDTO.setBrand(vehicle.getBrand());
        vehicleDTO.setModel(vehicle.getModel());
        vehicleDTO.setLicensePlate(vehicle.getLicensePlate());
        vehicleDTO.setOwner(ownerDTO);
        vehicleDTO.setServices(serviceDTOS);
        return vehicleDTO;
    }
}
