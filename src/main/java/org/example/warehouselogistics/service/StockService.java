package org.example.warehouselogistics.service;

import org.example.warehouselogistics.dto.StockCreateDto;
import org.example.warehouselogistics.dto.StockUpdateDto;
import org.example.warehouselogistics.entity.Stock;

import java.util.List;
import java.util.Optional;

public interface StockService {
    List<Stock> getAll();
    Stock getById(Long id);
    List<Stock> getByWarehouseId(Long warehouseId);
    Optional<Stock> getByWarehouseIdAndProductId(Long warehouseId, Long productId);
    void create(StockCreateDto dto);
    void update(Long id, StockUpdateDto dto);
    void delete(Long id);
}
