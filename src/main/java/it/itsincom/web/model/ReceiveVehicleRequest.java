package it.itsincom.web.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReceiveVehicleRequest {
    private String licensePlate;
    private String brand;
    private String model;
    private String ownerTaxCode;

    public ReceiveVehicleRequest(String licensePlate, String brand, String model, String ownerTaxCode) {
        this.licensePlate = licensePlate;
        this.brand = brand;
        this.model = model;
        this.ownerTaxCode = ownerTaxCode;
    }
}
