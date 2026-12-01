package com.fastcars.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fastcars.model.ContactQuery;

public interface ContactQueryRepository extends JpaRepository<ContactQuery, Long> {

    List<ContactQuery> findAllByOrderByCreatedAtDesc();

    long countByStatus(String status);
}