package com.fastcars.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fastcars.model.Brand;

public interface BrandRepository extends JpaRepository<Brand, Long> {

    boolean existsByNameIgnoreCase(String name);
}