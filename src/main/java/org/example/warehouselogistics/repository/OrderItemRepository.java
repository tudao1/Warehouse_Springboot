package org.example.warehouselogistics.repository;

import org.example.warehouselogistics.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    // Custom queries if needed, e.g., findByOrderId
}