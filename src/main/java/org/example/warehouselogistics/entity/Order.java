package org.example.warehouselogistics.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "source_warehouse_id", nullable = false)
    private Warehouse sourceWarehouse;

    @ColumnDefault("'PENDING'")
    @Lob
    @Column(name = "status")
    private String status;

    @ColumnDefault("0")
    @Column(name = "total_amount")
    private Double totalAmount;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;

    @ColumnDefault("'SALE'")
    @Lob
    @Column(name = "type")
    private String type;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    @JoinColumn(name = "order_group_id")
    private OrderGroup orderGroup;

    @ColumnDefault("0")
    @Column(name = "shipping_fee")
    private Double shippingFee;

    @Column(name = "destination_warehouse_id")
    private Long destinationWarehouseId;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    public void addItem(OrderItem item) {
        if (item == null) return;
        if (this.items == null) this.items = new ArrayList<>();
        // đảm bảo quan hệ 2 chiều
        item.setOrder(this);
        this.items.add(item);

        // tùy chọn: cập nhật totalAmount ở Java (nếu bạn dùng trigger DB thì có thể bỏ phần này)
        try {
            if (item.getProduct() != null && item.getProduct().getPrice() != null && item.getQuantity() != null) {
                BigDecimal price = item.getProduct().getPrice();
                double line = price.doubleValue() * item.getQuantity();
                this.totalAmount = (this.totalAmount == null ? 0.0 : this.totalAmount) + line;
            }
        } catch (Exception ignored) {
        }
    }

    public void removeItem(OrderItem item) {
        if (item == null || this.items == null) return;
        this.items.remove(item);
        item.setOrder(null);
        // bạn có thể trừ totalAmount tương tự nếu muốn
    }

}