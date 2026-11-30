package com.fastcars.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fastcars.model.Booking;
import com.fastcars.model.User;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    Optional<Booking> findByReference(String reference);

    boolean existsByReference(String reference);

    // All bookings of one customer, soonest pickup first
    List<Booking> findByUserOrderByStartDateAsc(User user);

    // Every booking, newest first (admin list)
    List<Booking> findAllByOrderByCreatedAtDesc();

    long countByStatus(String status);
}