package com.fastcars.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fastcars.model.Brand;
import com.fastcars.model.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findByStatusOrderByDailyRateAsc(String status);

    // How many vehicles use a brand (a brand with vehicles cannot be removed)
    long countByBrand(Brand brand);
}