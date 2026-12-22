package it.itsincom.web;

import it.itsincom.persistence.entity.Service;
import it.itsincom.service.ServiceService;
import it.itsincom.web.mapper.ServiceMapper;
import it.itsincom.web.model.ErrorResponse;
import it.itsincom.web.model.ReceiveVehicleRequest;
import it.itsincom.web.model.ServiceDTO;
import it.itsincom.web.model.ServiceListResponse;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.time.LocalDate;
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
    public Response findVehicleHistory(@PathParam("licensePlate") String licensePlate) {
        try{
            List<ServiceDTO> serviceDTOS = new ArrayList<>();
            for(Service service : serviceService.findVehicleHistory(licensePlate)) {
                serviceDTOS.add(serviceMapper.toDTO(service));
            }

            return Response.ok(new ServiceListResponse(serviceDTOS)).build();
        } catch (BadRequestException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorResponse(400, e.getMessage()))
                    .build();
        } catch (NotFoundException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorResponse(404, e.getMessage()))
                    .build();
        }
    }

    @POST
    @Path("/receive-vehicle")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response receiveVehicle(ReceiveVehicleRequest request) {
        try {
            if (request == null) {
                throw new BadRequestException("Request body is required");
            }

            Service service = serviceService.receiveVehicle(
                    request.getLicensePlate(),
                    request.getBrand(),
                    request.getModel(),
                    request.getOwnerTaxCode()
            );

            ServiceDTO serviceDTO = serviceMapper.toDTO(service);
            return Response.status(Response.Status.CREATED)
                    .entity(new ServiceListResponse(List.of(serviceDTO)))
                    .build();
        } catch (BadRequestException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorResponse(400, e.getMessage()))
                    .build();
        } catch (NotFoundException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorResponse(404, e.getMessage()))
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new ErrorResponse(500, "Unexpected internal error"))
                    .build();
        }
    }

    @POST
    @Path("/{id}/next-status")
    @Produces(MediaType.APPLICATION_JSON)
    public Response nextStatus(@PathParam("id") String serviceId) {
        try {
            Service service = serviceService.nextStatus(Integer.parseInt(serviceId));
            ServiceDTO serviceDTO = serviceMapper.toDTO(service);
            return Response.ok(new ServiceListResponse(List.of(serviceDTO))).build();
        } catch (BadRequestException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorResponse(400, e.getMessage()))
                    .build();
        } catch (NotFoundException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorResponse(404, e.getMessage()))
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new ErrorResponse(500, "Unexpected internal error"))
                    .build();
        }
    }

    @GET
    @Path("/present/export")
    @Produces("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
    public Response exportPresentVehicles() {
        try {
            byte[] xlsx = serviceService.exportPresentVehicles();
            String filename = "vehicles_present_" + LocalDate.now() + ".xlsx";

            return Response.ok(xlsx)
                    .header("Content-Disposition", "attachment; filename=\"" + filename + "\"")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .type(MediaType.APPLICATION_JSON)
                    .entity(new ErrorResponse(500, "Unexpected internal error"))
                    .build();
        }
    }

}
