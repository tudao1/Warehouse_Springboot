package org.example.warehouselogistics.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderUpdateDto {
    private String status;
    private Double totalAmount;
    // No user/warehouse update for security
}