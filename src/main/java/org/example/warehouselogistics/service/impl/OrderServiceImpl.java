package org.example.warehouselogistics.service.impl;

import org.example.warehouselogistics.entity.Order;
import org.example.warehouselogistics.repository.OrderRepository;
import org.example.warehouselogistics.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    @Override
    public List<Order> findAllPending() {
        return orderRepository.findByStatus("PENDING");
    }

    @Override
    public Optional<Order> findById(Long id) {
        return orderRepository.findById(id);
    }

    @Override
    public Order save(Order order) {
        return orderRepository.save(order);
    }

    @Override
    public void delete(Long id) {
        orderRepository.deleteById(id);
    }

    @Override
    public List<Order> searchByKeyWord(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAll(); // Nếu keyword rỗng, trả về toàn bộ users
        }
        return orderRepository.searchByKeyword(keyword.trim());
    }
}