package org.example.warehouselogistics.service.impl;

import org.example.warehouselogistics.dto.DriverCreateDto;
import org.example.warehouselogistics.dto.DriverUpdateDto;
import org.example.warehouselogistics.entity.Driver;
import org.example.warehouselogistics.entity.User;
import org.example.warehouselogistics.repository.DriverRepository;
import org.example.warehouselogistics.repository.UserRepository;
import org.example.warehouselogistics.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverServiceImpl implements DriverService {

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<Driver> getAllDrivers() {
        List<Driver> drivers = driverRepository.findAll();
        System.out.println("Danh sách drivers từ DB: " + drivers); // Log debug
        return drivers;
    }

    @Override
    public Driver getDriverById(Long id) {
        return driverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Driver not found"));
    }

    @Override
    public Driver createDriver(DriverCreateDto dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!"DRIVER".equals(user.getRole())) {
            throw new RuntimeException("Selected user is not a DRIVER");
        }

        Driver driver = new Driver();
        driver.setUser(user);
        driver.setCurrentLat(dto.getCurrentLat());
        driver.setCurrentLng(dto.getCurrentLng());
        driver.setScore(dto.getScore());
        driver.setStatus(dto.getStatus());

        return driverRepository.save(driver);
    }

    @Override
    public Driver updateDriver(Long id, DriverUpdateDto dto) {
        Driver driver = getDriverById(id);
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!"DRIVER".equals(user.getRole())) {
            throw new RuntimeException("Selected user is not a DRIVER");
        }

        driver.setUser(user);
        driver.setCurrentLat(dto.getCurrentLat());
        driver.setCurrentLng(dto.getCurrentLng());
        driver.setScore(dto.getScore());
        driver.setStatus(dto.getStatus());

        return driverRepository.save(driver);
    }

    @Override
    public void deleteDriver(Long id) {
        driverRepository.deleteById(id);
    }
    @Override
    public List<Driver> searchByKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllDrivers(); // Nếu keyword rỗng, trả về toàn bộ users
        }
        return driverRepository.searchByKeyword(keyword.trim());
    }
}