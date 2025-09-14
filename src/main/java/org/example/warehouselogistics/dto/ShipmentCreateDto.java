package org.example.warehouselogistics.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ShipmentCreateDto {
    @NotNull(message = "ID đơn hàng là bắt buộc")
    private Long orderId;

    @NotNull(message = "ID tài xế là bắt buộc")
    private Long driverId;

    private LocalDateTime assignedAt;

    private LocalDateTime deliveredAt;
}