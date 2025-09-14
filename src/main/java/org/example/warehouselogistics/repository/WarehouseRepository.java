package org.example.warehouselogistics.repository;

import org.example.warehouselogistics.entity.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {
    @Query("SELECT w FROM Warehouse w WHERE LOWER(w.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(w.address) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Warehouse> searchByKeyword(@Param("keyword") String keyword);
}
