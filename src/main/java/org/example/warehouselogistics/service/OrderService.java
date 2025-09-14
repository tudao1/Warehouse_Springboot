package org.example.warehouselogistics.service;

import org.example.warehouselogistics.entity.Order;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface OrderService {
    List<Order> findAll();

    List<Order> searchByKeyWord(String keyword);
    List<Order> findAllPending();
    Optional<Order> findById(Long id);
    Order save(Order order);
    void delete(Long id);
}