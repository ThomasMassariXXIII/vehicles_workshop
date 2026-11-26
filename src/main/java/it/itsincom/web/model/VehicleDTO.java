package it.itsincom.web.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class VehicleDTO {
    @Getter
    @Setter
    public static class OwnerDTO {
        private int id;
        private String firstName;
        private String lastName;
        private String taxCode;
    }

    @Getter
    @Setter
    public static class ServiceDTO{
        private int id;
        private String status;
        private LocalDateTime arrivedAt;
        private LocalDateTime startedAt;
        private LocalDateTime finishedAt;
        private LocalDateTime deliveredAt;
    }

    private int id;
    private String brand;
    private String model;
    private String licensePlate;
    private List<ServiceDTO> services;
    private OwnerDTO owner;
}
