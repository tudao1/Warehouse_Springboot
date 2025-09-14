package org.example.warehouselogistics.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "shipments")
public class Shipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Gắn trực tiếp với 1 order EXPRESS
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    // Hoặc gắn với 1 nhóm đơn TRANSFER
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_group_id")
    private OrderGroup orderGroup;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_id")
    private Driver driver;

    @Column(name = "status")
    private String status = "ASSIGNED";

    @Column(name = "created_at")
    private Instant createdAt = Instant.now();

    @Column(name = "shipping_fee")
    private Double shippingFee;
}
