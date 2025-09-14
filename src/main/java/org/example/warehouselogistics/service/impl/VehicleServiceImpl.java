//package org.example.warehouselogistics.service.impl;
//
//import org.example.warehouselogistics.dto.VehicleCreateDto;
//import org.example.warehouselogistics.dto.VehicleUpdateDto;
//import org.example.warehouselogistics.entity.Driver;
//import org.example.warehouselogistics.entity.Vehicle;
//import org.example.warehouselogistics.repository.DriverRepository;
//import org.example.warehouselogistics.repository.VehicleRepository;
//import org.example.warehouselogistics.service.VehicleService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class VehicleServiceImpl implements VehicleService {
//
//    @Autowired
//    private VehicleRepository vehicleRepository;
//
//    @Autowired
//    private DriverRepository driverRepository;
//
//    @Override
//    public List<Vehicle> getAllVehicles() {
//        return vehicleRepository.findAll();
//    }
//
//    @Override
//    public Vehicle getVehicleById(Long id) {
//        return vehicleRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Vehicle not found"));
//    }
//
//    @Override
//    public Vehicle createVehicle(VehicleCreateDto dto) {
//        if (vehicleRepository.existsByLicensePlate(dto.getLicensePlate())) {
//            throw new RuntimeException("License plate already exists");
//        }
//        Vehicle v = new Vehicle();
//        v.setLicensePlate(dto.getLicensePlate());
//        v.setType(dto.getType());
//        v.setCapacity(dto.getCapacity());
//        v.setStatus(dto.getStatus());
//
//        if (dto.getDriverId() != null) {
//            Driver driver = driverRepository.findById(dto.getDriverId())
//                    .orElseThrow(() -> new RuntimeException("Driver not found"));
//            v.setDriver(driver);
//        }
//
//        return vehicleRepository.save(v);
//    }
//
//    @Override
//    public Vehicle updateVehicle(Long id, VehicleUpdateDto dto) {
//        Vehicle v = getVehicleById(id);
//        v.setLicensePlate(dto.getLicensePlate());
//        v.setType(dto.getType());
//        v.setCapacity(dto.getCapacity());
//        v.setStatus(dto.getStatus());
//
//        if (dto.getDriverId() != null) {
//            Driver driver = driverRepository.findById(dto.getDriverId())
//                    .orElseThrow(() -> new RuntimeException("Driver not found"));
//            v.setDriver(driver);
//        } else {
//            v.setDriver(null);
//        }
//
//        return vehicleRepository.save(v);
//    }
//
//    @Override
//    public void deleteVehicle(Long id) {
//        vehicleRepository.deleteById(id);
//    }
//}
