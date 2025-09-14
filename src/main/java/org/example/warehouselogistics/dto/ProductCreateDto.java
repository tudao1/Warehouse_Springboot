package org.example.warehouselogistics.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductCreateDto {
    @NotNull
    private Long id;

    @NotNull
    @Size(max = 150)
    private String name;

    @NotNull
    private BigDecimal price;

    private Double weight;

    @NotNull
    private Long categoryId; // lưu id category
}
