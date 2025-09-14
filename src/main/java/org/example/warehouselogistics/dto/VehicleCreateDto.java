package org.example.warehouselogistics.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleCreateDto {
    private String licensePlate;
    private String type;
    private Double capacityWeight;
    private Integer capacity;
}
