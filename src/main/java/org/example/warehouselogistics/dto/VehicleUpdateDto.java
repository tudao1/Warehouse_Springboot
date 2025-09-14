package org.example.warehouselogistics.dto.vehicle;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleUpdateDto {
    private String licensePlate;
    private String type;
    private Double capacityWeight;
    private String status;
    private Integer capacity;
}
