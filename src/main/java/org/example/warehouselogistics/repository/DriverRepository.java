package org.example.warehouselogistics.repository;

import org.example.warehouselogistics.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    @Query("SELECT d FROM Driver d JOIN d.user u WHERE LOWER(u.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(d.status) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Driver> searchByKeyword(@Param("keyword") String keyword);
}
