package org.example.warehouselogistics.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockUpdateDto {

    @NotNull
    private Long id;

    @NotNull
    private Long warehouseId;

    @NotNull
    private Long productId;

    @NotNull
    private Integer quantity;
}
