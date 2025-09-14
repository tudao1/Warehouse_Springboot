package org.example.warehouselogistics.service;

import org.example.warehouselogistics.dto.WarehouseCreateDto;
import org.example.warehouselogistics.dto.WarehouseUpdateDto;
import org.example.warehouselogistics.entity.Warehouse;

import java.util.List;

public interface WarehouseService {
    List<Warehouse> getAllWarehouses();
    List<Warehouse> searchByKeyword(String keyword);
    Warehouse getWarehouseById(Long id);
    Warehouse createWarehouse(WarehouseCreateDto dto);
    Warehouse updateWarehouse(Long id, WarehouseUpdateDto dto);
    void deleteWarehouse(Long id);
}
