package com.fastcars.controller;

import com.fastcars.model.Booking;
import com.fastcars.model.User;
import com.fastcars.service.BookingService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.mvc.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;

// Creating a booking and showing the "Booking received" page
@Controller
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/bookings")
    public String create(@RequestAttribute("currentUser") User user,
                         @RequestParam Long vehicleId,
                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
                         @RequestParam String fullName, @RequestParam String phone,
                         @RequestParam(defaultValue = "") String notes,
                         RedirectAttributes redirect) {
        try {
            Booking booking = bookingService.create(user, vehicleId, startDate, endDate, fullName, phone, notes);
            return "redirect:/booking/" + booking.getReference();
        } catch (IllegalArgumentException e) {
            // A flash attribute survives exactly one redirect, which is perfect for an error message
            redirect.addFlashAttribute("bookingError", e.getMessage());
            return "redirect:/cars/" + vehicleId;
        }
    }

    @GetMapping("/booking/{reference}")
    public String confirmation(@PathVariable String reference,
                               @RequestAttribute("currentUser") User user, Model model) {
        Booking booking = bookingService.findByReference(reference);

        // Only the owner (or an admin) may see a booking. Everyone else gets 404
        boolean allowed = booking != null
                && (booking.getUser().getId().equals(user.getId()) || user.isAdmin());
        if (!allowed) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        model.addAttribute("booking", booking);
        return "booked";
    }
}