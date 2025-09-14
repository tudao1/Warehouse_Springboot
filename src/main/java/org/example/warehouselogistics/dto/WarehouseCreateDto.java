package org.example.warehouselogistics.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WarehouseCreateDto {

    @NotBlank(message = "Tên kho không được để trống")
    @Size(max = 100)
    private String name;

    @Size(max = 255)
    private String address;

    @Size(max = 50)
    private String region;

    private Double lat;
    private Double lng;
}
