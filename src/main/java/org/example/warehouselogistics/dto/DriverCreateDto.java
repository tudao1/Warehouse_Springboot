package org.example.warehouselogistics.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DriverCreateDto {

    @NotNull(message = "User is required")
    private Long userId; // liên kết User có role = DRIVER

    private Double currentLat;
    private Double currentLng;

    private Integer score = 0;

    private String status = "OFFLINE";
}
