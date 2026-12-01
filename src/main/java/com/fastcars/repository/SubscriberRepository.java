package com.fastcars.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fastcars.model.Subscriber;

public interface SubscriberRepository extends JpaRepository<Subscriber, Long> {

    boolean existsByEmail(String email);

    List<Subscriber> findAllByOrderByCreatedAtDesc();
}