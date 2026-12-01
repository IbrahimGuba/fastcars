package com.fastcars.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fastcars.model.Testimonial;

public interface TestimonialRepository extends JpaRepository<Testimonial, Long> {

    List<Testimonial> findByStatusOrderByIdAsc(String status);

    long countByStatus(String status);
}