package it.itsincom.web.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class VehicleListResponse {
    private final List<VehicleDTO> vehicleDTOList;

    public VehicleListResponse(List<VehicleDTO> vehicleDTOList) {
        this.vehicleDTOList = vehicleDTOList;
    }
}
