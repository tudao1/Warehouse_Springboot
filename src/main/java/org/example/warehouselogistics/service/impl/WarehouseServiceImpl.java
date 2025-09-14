package org.example.warehouselogistics.service.impl;

import org.example.warehouselogistics.dto.WarehouseCreateDto;
import org.example.warehouselogistics.dto.WarehouseUpdateDto;
import org.example.warehouselogistics.entity.User;
import org.example.warehouselogistics.entity.Warehouse;
import org.example.warehouselogistics.repository.WarehouseRepository;
import org.example.warehouselogistics.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Override
    public List<Warehouse> getAllWarehouses() {
        return warehouseRepository.findAll();
    }

    @Override
    public Warehouse getWarehouseById(Long id) {
        return warehouseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse not found with ID: " + id));
    }

    @Override
    public Warehouse createWarehouse(WarehouseCreateDto dto) {
        Warehouse warehouse = new Warehouse();
        warehouse.setId(System.currentTimeMillis()); // Tạm, có thể dùng @GeneratedValue sau
        warehouse.setName(dto.getName());
        warehouse.setAddress(dto.getAddress());
        warehouse.setRegion(dto.getRegion());
        warehouse.setLat(dto.getLat());
        warehouse.setLng(dto.getLng());
        return warehouseRepository.save(warehouse);
    }

    @Override
    public Warehouse updateWarehouse(Long id, WarehouseUpdateDto dto) {
        Warehouse warehouse = getWarehouseById(id);
        warehouse.setName(dto.getName());
        warehouse.setAddress(dto.getAddress());
        warehouse.setRegion(dto.getRegion());
        warehouse.setLat(dto.getLat());
        warehouse.setLng(dto.getLng());
        return warehouseRepository.save(warehouse);
    }

    @Override
    public void deleteWarehouse(Long id) {
        if (!warehouseRepository.existsById(id)) {
            throw new RuntimeException("Warehouse not found with ID: " + id);
        }
        warehouseRepository.deleteById(id);
    }
    @Override
    public List<Warehouse> searchByKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllWarehouses(); // Nếu keyword rỗng, trả về toàn bộ users
        }
        return warehouseRepository.searchByKeyword(keyword.trim());
    }
}
