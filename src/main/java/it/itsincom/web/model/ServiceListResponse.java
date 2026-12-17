package it.itsincom.web.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ServiceListResponse {
    private List<ServiceDTO> serviceDTOS;

    public ServiceListResponse(List<ServiceDTO> serviceDTOS) {
        this.serviceDTOS = serviceDTOS;
    }
}
