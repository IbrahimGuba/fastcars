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
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

// Creating bookings, the confirmation page, the Trips page and cancelling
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
        Booking booking = findOwnBooking(reference, user, true);
        model.addAttribute("booking", booking);
        return "booked";
    }

    // ---- Trips ----

    @GetMapping("/trips")
    public String trips(@RequestAttribute("currentUser") User user,
                        @RequestParam(defaultValue = "upcoming") String tab,
                        @RequestParam(required = false) String cancelled, Model model) {
        List<Booking> all = bookingService.findForUser(user);

        // Upcoming: soonest first. Past: most recent first
        List<Booking> upcoming = all.stream().filter(Booking::isUpcoming).toList();
        List<Booking> past = all.stream().filter(b -> !b.isUpcoming())
                .sorted(Comparator.comparing(Booking::getStartDate).reversed()).toList();

        boolean showPast = tab.equals("past");

        model.addAttribute("trips", showPast ? past : upcoming);
        model.addAttribute("tab", showPast ? "past" : "upcoming");
        model.addAttribute("upcomingCount", upcoming.size());
        model.addAttribute("pastCount", past.size());
        model.addAttribute("completedCount", all.stream().filter(Booking::isCompleted).count());
        model.addAttribute("bookedValue", all.stream()
                .filter(b -> !b.getStatus().equals("CANCELLED")).mapToInt(Booking::getTotal).sum());
        model.addAttribute("cancelled", cancelled != null);
        return "trips";
    }

    @PostMapping("/bookings/{reference}/cancel")
    public String cancel(@PathVariable String reference, @RequestAttribute("currentUser") User user) {
        // Only the owner may cancel, so admins are not allowed here (false)
        Booking booking = findOwnBooking(reference, user, false);
        bookingService.cancel(booking);
        return "redirect:/trips?cancelled";
    }

    // Returns the booking if it belongs to the user (or the user is an admin and allowed), otherwise 404
    private Booking findOwnBooking(String reference, User user, boolean adminAllowed) {
        Booking booking = bookingService.findByReference(reference);
        boolean isOwner = booking != null && booking.getUser().getId().equals(user.getId());
        if (!isOwner && !(adminAllowed && booking != null && user.isAdmin())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return booking;
    }
}