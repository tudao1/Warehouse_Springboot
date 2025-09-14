package org.example.warehouselogistics.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

@Getter
@Setter
@Entity
@Table(name = "vehicles")
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(max = 50)
    @NotNull
    @Column(name = "license_plate", nullable = false, length = 50)
    private String licensePlate;

    @NotNull
    @Lob
    @Column(name = "type", nullable = false)
    private String type;

    @NotNull
    @Column(name = "capacity_weight", nullable = false)
    private Double capacityWeight;

    @ColumnDefault("'AVAILABLE'")
    @Lob
    @Column(name = "status")
    private String status;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "capacity", nullable = false)
    private Integer capacity;

}