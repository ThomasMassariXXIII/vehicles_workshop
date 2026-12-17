package it.itsincom.web;

import it.itsincom.persistence.entity.Service;
import it.itsincom.service.ServiceService;
import it.itsincom.web.mapper.ServiceMapper;
import it.itsincom.web.model.ServiceDTO;
import it.itsincom.web.model.ServiceListResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.ArrayList;
import java.util.List;

@Path("/services")
public class ServiceResource {
    private final ServiceService serviceService;
    private final ServiceMapper serviceMapper;

    public ServiceResource(ServiceService serviceService, ServiceMapper serviceMapper) {
        this.serviceService = serviceService;
        this.serviceMapper = serviceMapper;
    }

    @GET
    @Path("/{licensePlate}/history")
    @Produces(MediaType.APPLICATION_JSON)
    public ServiceListResponse findVehicleHistory(@PathParam("licensePlate") String licensePlate) {
        List<ServiceDTO> serviceDTOS = new ArrayList<>();
        for(Service service : serviceService.findVehicleHistory(licensePlate)) {
            serviceDTOS.add(serviceMapper.toDTO(service));
        }

        return new ServiceListResponse(serviceDTOS);
    }
}
