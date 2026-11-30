package com.fastcars.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// One car rental made by one customer. One row in the "bookings" table.
@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // The short code shown to the customer, like 08AB428B
    @Column(nullable = false, unique = true, length = 8)
    private String reference;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    private LocalDate startDate;
    private LocalDate endDate;

    private int days;
    private int total;

    @Column(nullable = false, length = 20)
    private String status = "PENDING";   // PENDING, CONFIRMED or CANCELLED

    // Contact details typed on the booking form (can differ from the account)
    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, length = 30)
    private String phone;

    @Column(length = 500)
    private String notes;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Booking() { }

    public Booking(String reference, User user, Vehicle vehicle, LocalDate startDate, LocalDate endDate,
                   int days, int total, String fullName, String phone, String notes) {
        this.reference = reference;
        this.user = user;
        this.vehicle = vehicle;
        this.startDate = startDate;
        this.endDate = endDate;
        this.days = days;
        this.total = total;
        this.fullName = fullName;
        this.phone = phone;
        this.notes = notes;
    }

    // The words shown on the status badge, used in templates as booking.statusLabel
    public String getStatusLabel() {
        return switch (status) {
            case "CONFIRMED" -> "Confirmed";
            case "CANCELLED" -> "Cancelled";
            default -> "Awaiting confirmation";
        };
    }
    
    // Not cancelled, and the return date has not passed yet
    public boolean isUpcoming() {
        return !status.equals("CANCELLED") && !endDate.isBefore(LocalDate.now());
    }

    // Confirmed by the owner and the return date has passed
    public boolean isCompleted() {
        return status.equals("CONFIRMED") && endDate.isBefore(LocalDate.now());
    }

    public Long getId() { return id; }
    public String getReference() { return reference; }
    public User getUser() { return user; }
    public Vehicle getVehicle() { return vehicle; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public int getDays() { return days; }
    public int getTotal() { return total; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
    public String getNotes() { return notes; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}