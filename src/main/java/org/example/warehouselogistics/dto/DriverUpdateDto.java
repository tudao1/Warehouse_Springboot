package org.example.warehouselogistics.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DriverUpdateDto {

    @NotNull(message = "User is required")
    private Long userId;

    private Double currentLat;
    private Double currentLng;

    private Integer score;

    private String status;
}
