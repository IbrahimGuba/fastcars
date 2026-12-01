package com.fastcars.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fastcars.model.Booking;
import com.fastcars.model.User;
import com.fastcars.model.Vehicle;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    Optional<Booking> findByReference(String reference);

    boolean existsByReference(String reference);

    // All bookings of one customer, soonest pickup first
    List<Booking> findByUserOrderByStartDateAsc(User user);

    // Every booking, newest first (admin list)
    List<Booking> findAllByOrderByCreatedAtDesc();

    long countByStatus(String status);

    // Does this vehicle have any booking at all? (a vehicle with bookings cannot be removed)
    boolean existsByVehicle(Vehicle vehicle);

    // Is there a booking with this status that starts before "end" and finishes after "start"? (an overlap)
    boolean existsByVehicleAndStatusAndStartDateLessThanAndEndDateGreaterThan(Vehicle vehicle, String status,
                                                                               LocalDate end, LocalDate start);
}