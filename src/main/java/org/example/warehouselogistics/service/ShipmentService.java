//package org.example.warehouselogistics.service;
//
//import org.example.warehouselogistics.dto.ShipmentCreateDto;
//import org.example.warehouselogistics.dto.ShipmentUpdateDto;
//import org.example.warehouselogistics.entity.Driver;
//import org.example.warehouselogistics.entity.Order;
//import org.example.warehouselogistics.entity.Shipment;
//import org.example.warehouselogistics.repository.DriverRepository;
//import org.example.warehouselogistics.repository.OrderRepository;
//import org.example.warehouselogistics.repository.ShipmentRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import jakarta.persistence.EntityNotFoundException;
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Service
//public class ShipmentService {
//
//    private final ShipmentRepository shipmentRepository;
//    private final OrderRepository orderRepository;
//    private final DriverRepository driverRepository;
//
//    @Autowired
//    public ShipmentService(ShipmentRepository shipmentRepository, OrderRepository orderRepository, DriverRepository driverRepository) {
//        this.shipmentRepository = shipmentRepository;
//        this.orderRepository = orderRepository;
//        this.driverRepository = driverRepository;
//    }
//
//    public List<Shipment> getAllShipments() {
//        return shipmentRepository.findAll();
//    }
//
//    public Shipment getShipmentById(Long id) {
//        return shipmentRepository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy vận chuyển với id: " + id));
//    }
//
//    public void createShipment(ShipmentCreateDto dto) {
//        Order order = orderRepository.findById(dto.getOrderId())
//                .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy đơn hàng với id: " + dto.getOrderId()));
//        Driver driver = driverRepository.findById(dto.getDriverId())
//                .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy tài xế với id: " + dto.getDriverId()));
//
//        Shipment shipment = new Shipment();
//        shipment.setOrder(order);
//        shipment.setDriver(driver);
//        shipment.setAssignedAt(dto.getAssignedAt() != null ? dto.getAssignedAt() : LocalDateTime.now());
//        shipment.setDeliveredAt(dto.getDeliveredAt());
//
//        shipmentRepository.save(shipment);
//    }
//
//    public void updateShipment(Long id, ShipmentUpdateDto dto) {
//        Shipment shipment = getShipmentById(id);
//        Order order = orderRepository.findById(dto.getOrderId())
//                .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy đơn hàng với id: " + dto.getOrderId()));
//        Driver driver = driverRepository.findById(dto.getDriverId())
//                .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy tài xế với id: " + dto.getDriverId()));
//
//        shipment.setOrder(order);
//        shipment.setDriver(driver);
//        shipment.setAssignedAt(dto.getAssignedAt() != null ? dto.getAssignedAt() : LocalDateTime.now());
//        shipment.setDeliveredAt(dto.getDeliveredAt());
//
//        shipmentRepository.save(shipment);
//    }
//
//    public void deleteShipment(Long id) {
//        Shipment shipment = getShipmentById(id);
//        shipmentRepository.delete(shipment);
//    }
//}