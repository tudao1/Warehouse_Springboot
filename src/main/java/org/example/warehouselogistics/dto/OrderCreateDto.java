package org.example.warehouselogistics.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderCreateDto {
    @NotNull(message = "Mã kho nguồn là bắt buộc")
    private Long warehouseId;

    @NotBlank(message = "Trạng thái là bắt buộc")
    private String status = "PENDING";

    @NotNull(message = "Tổng giá trị là bắt buộc")
    private Double totalAmount = 0.0;
}