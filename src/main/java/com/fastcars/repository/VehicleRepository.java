package com.fastcars.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fastcars.model.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // Spring writes the SQL from the method name:
    // SELECT * FROM vehicles WHERE status = ? ORDER BY daily_rate ASC
    List<Vehicle> findByStatusOrderByDailyRateAsc(String status);
}