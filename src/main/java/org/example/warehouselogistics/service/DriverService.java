package org.example.warehouselogistics.service;

import org.example.warehouselogistics.dto.DriverCreateDto;
import org.example.warehouselogistics.dto.DriverUpdateDto;
import org.example.warehouselogistics.entity.Driver;

import java.util.List;

public interface DriverService {
    List<Driver> getAllDrivers();
    List<Driver> searchByKeyword(String keyword);
    Driver getDriverById(Long id);
    Driver createDriver(DriverCreateDto dto);
    Driver updateDriver(Long id, DriverUpdateDto dto);
    void deleteDriver(Long id);
}
