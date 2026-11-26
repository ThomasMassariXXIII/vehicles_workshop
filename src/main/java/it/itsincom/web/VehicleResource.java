package it.itsincom.web;

import it.itsincom.persistence.entity.Vehicle;
import it.itsincom.service.VehicleService;
import it.itsincom.web.mapper.VehicleMapper;
import it.itsincom.web.model.VehicleDTO;
import it.itsincom.web.model.VehicleListResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.ArrayList;
import java.util.List;

@Path("/vehicles")
public class VehicleResource {
    private VehicleService vehicleService;
    private VehicleMapper vehicleMapper;

    public VehicleResource(VehicleService vehicleService, VehicleMapper vehicleMapper) {
        this.vehicleService = vehicleService;
        this.vehicleMapper = vehicleMapper;
    }

    @GET
    @Path("/in-workshop")
    @Produces(MediaType.APPLICATION_JSON)
    public VehicleListResponse findInWorkshop(){
        List<VehicleDTO> vehicleDTOS = new ArrayList<>();
        for (Vehicle vehicle : vehicleService.findInWorkshop()) {
            vehicleDTOS.add(vehicleMapper.toDTO(vehicle));
        }

        return new VehicleListResponse(vehicleDTOS);
    }
}
