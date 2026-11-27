package com.fastcars.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fastcars.model.Brand;

// JpaRepository already provides findAll, findById, save, deleteById and count
public interface BrandRepository extends JpaRepository<Brand, Long> {
}