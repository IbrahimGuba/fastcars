package com.fastcars.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.fastcars.model.Booking;
import com.fastcars.model.User;
import com.fastcars.model.Vehicle;
import com.fastcars.repository.BookingRepository;

// Booking rules: validation, price calculation and reference codes
@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final VehicleService vehicleService;

    public BookingService(BookingRepository bookingRepository, VehicleService vehicleService) {
        this.bookingRepository = bookingRepository;
        this.vehicleService = vehicleService;
    }

    // Throws IllegalArgumentException with a message the customer can read if something is wrong
    public Booking create(User user, Long vehicleId, LocalDate start, LocalDate end,
                          String fullName, String phone, String notes) {
        Vehicle vehicle = vehicleService.findById(vehicleId);
        if (vehicle == null) {
            throw new IllegalArgumentException("This vehicle is not available.");
        }
        if (fullName.isBlank() || phone.isBlank()) {
            throw new IllegalArgumentException("Please enter your name and phone number.");
        }
        if (start.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("The pickup date cannot be in the past.");
        }
        if (notes.length() > 500) {
            throw new IllegalArgumentException("Notes must be 500 characters or fewer.");
        }

        // Rental days = return date minus pickup date (26 to 30 Nov = 4 days)
        long days = ChronoUnit.DAYS.between(start, end);
        if (days < 1) {
            throw new IllegalArgumentException("The return date must be after the pickup date.");
        }
        if (days > 365) {
            throw new IllegalArgumentException("A booking can be at most 365 days.");
        }

        
        // The total is always calculated here from the database price
        int total = (int) days * vehicle.getDailyRate();

        Booking booking = new Booking(newReference(), user, vehicle, start, end, (int) days, total,
                fullName.trim(), phone.trim(), notes.trim());
        return bookingRepository.save(booking);
    }

    public Booking findByReference(String reference) {
        return bookingRepository.findByReference(reference).orElse(null);
    }

        public List<Booking> findForUser(User user) {
        return bookingRepository.findByUserOrderByStartDateAsc(user);
    }

    // Only trips that are still upcoming can be cancelled
    public void cancel(Booking booking) {
        if (booking.isUpcoming()) {
            booking.setStatus("CANCELLED");
            bookingRepository.save(booking);
        }
    }

    // status null = every booking. Otherwise only PENDING, CONFIRMED or CANCELLED
    public List<Booking> findAll(String status) {
        List<Booking> all = bookingRepository.findAllByOrderByCreatedAtDesc();
        if (status == null) {
            return all;
        }
        return all.stream().filter(b -> b.getStatus().equals(status)).toList();
    }

    public long count() {
        return bookingRepository.count();
    }

    public long countByStatus(String status) {
        return bookingRepository.countByStatus(status);
    }

    // Only a waiting booking that has not already ended can be confirmed
    public void confirm(Booking booking) {
        if (!booking.getStatus().equals("PENDING") || !booking.isUpcoming()) {
            return;
        }

        // A car cannot be confirmed twice for overlapping dates (a return day may equal the next pickup day)
        if (bookingRepository.existsByVehicleAndStatusAndStartDateLessThanAndEndDateGreaterThan(
                booking.getVehicle(), "CONFIRMED", booking.getEndDate(), booking.getStartDate())) {
            throw new IllegalArgumentException("This car is already confirmed for overlapping dates. Cancel one of the two bookings first.");
        }

        booking.setStatus("CONFIRMED");
        bookingRepository.save(booking);
    }

    // 8 random letters/digits like 08AB428B. Try again in the rare case it already exists
    private String newReference() {
        String reference;
        do {
            reference = UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
        } while (bookingRepository.existsByReference(reference));
        return reference;
    }
}