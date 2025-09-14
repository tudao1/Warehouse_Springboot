package org.example.warehouselogistics.repository;

import org.example.warehouselogistics.entity.Order;
import org.example.warehouselogistics.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT o FROM Order o WHERE o.status = :status")
    List<Order> findByStatus(String status);

    @Query("SELECT o FROM Order o " +
            "JOIN o.sourceWarehouse w " +
            "WHERE LOWER(w.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "   OR LOWER(w.address) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Order> searchByKeyword(@Param("keyword") String keyword);


}