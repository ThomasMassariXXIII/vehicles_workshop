package it.itsincom.web;

import it.itsincom.persistence.entity.Vehicle;
import it.itsincom.service.VehicleService;
import it.itsincom.web.mapper.VehicleMapper;
import it.itsincom.web.model.ErrorResponse;
import it.itsincom.web.model.VehicleDTO;
import it.itsincom.web.model.VehicleListResponse;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.time.LocalDate;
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

    @GET
    @Path("/in-workshop/on-date")
    @Produces(MediaType.APPLICATION_JSON)
    public Response findInWorkshopOnDate(@QueryParam("date") LocalDate date){
        try{
            List<VehicleDTO> vehicleDTOS = new ArrayList<>();
            for(Vehicle vehicle : vehicleService.findInWorkshopOnDate(date)) {
                vehicleDTOS.add(vehicleMapper.toDTO(vehicle));
            }
            return Response.ok(new VehicleListResponse(vehicleDTOS)).build();
        } catch (BadRequestException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorResponse(400, e.getMessage()))
                    .build();
        }
    }
}
