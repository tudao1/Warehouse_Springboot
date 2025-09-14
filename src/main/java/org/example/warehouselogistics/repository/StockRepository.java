package org.example.warehouselogistics.repository;

import org.example.warehouselogistics.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StockRepository extends JpaRepository<Stock, Long> {
    Optional<Stock> findByWarehouseIdAndProductId(Long warehouseId, Long productId);
    List<Stock> findByWarehouseId(Long warehouseId);
}
