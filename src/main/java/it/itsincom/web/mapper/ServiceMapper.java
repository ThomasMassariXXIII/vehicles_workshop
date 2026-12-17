package it.itsincom.web.mapper;

import it.itsincom.persistence.entity.Service;
import it.itsincom.web.model.ServiceDTO;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ServiceMapper {
    public ServiceDTO toDTO(Service service) {
        ServiceDTO serviceDTO = new ServiceDTO();
        serviceDTO.setId(service.getId());
        serviceDTO.setStatus(service.getStatus());
        serviceDTO.setArrivedAt(service.getArrivedAt());
        serviceDTO.setStartedAt(service.getStartedAt());
        serviceDTO.setFinishedAt(service.getFinishedAt());
        serviceDTO.setDeliveredAt(service.getDeliveredAt());
        return serviceDTO;
    }
}
