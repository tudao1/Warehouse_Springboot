package org.example.warehouselogistics.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleResponseDto {
    private Long id;
    private String licensePlate;
    private String type;
    private Double capacityWeight;
    private String status;
    private Integer capacity;
}
