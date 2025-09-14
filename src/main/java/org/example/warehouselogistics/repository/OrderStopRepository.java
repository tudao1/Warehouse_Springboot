package org.example.warehouselogistics.repository;

import org.example.warehouselogistics.entity.OrderStop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderStopRepository extends JpaRepository<OrderStop, Long> {
    List<OrderStop> findByOrderGroupId(Long orderGroupId);
}