
package com.fastcars.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fastcars.model.Booking;
import com.fastcars.service.BookingService;
import com.fastcars.service.ContactQueryService;
import com.fastcars.service.SubscriberService;
import com.fastcars.service.UserService;

// The owner console. AuthInterceptor already blocks everyone who is not an admin from /admin/**
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final BookingService bookingService;
    private final SubscriberService subscriberService;
    private final ContactQueryService contactQueryService;

    public AdminController(UserService userService, BookingService bookingService,
                           SubscriberService subscriberService, ContactQueryService contactQueryService) {
        this.userService = userService;
        this.bookingService = bookingService;
        this.subscriberService = subscriberService;
        this.contactQueryService = contactQueryService;
    }

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("userCount", userService.count());
        model.addAttribute("bookingCount", bookingService.count());
        model.addAttribute("pendingCount", bookingService.countByStatus("PENDING"));
        model.addAttribute("subscriberCount", subscriberService.count());
        model.addAttribute("queryCount", contactQueryService.count());
        return "admin/dashboard";
    }

    @GetMapping("/bookings")
    public String bookings(@RequestParam(defaultValue = "all") String status, Model model) {
        // Only these tabs exist. Anything else in the URL shows "all"
        String tab = status.toLowerCase();
        if (!List.of("pending", "confirmed", "cancelled").contains(tab)) {
            tab = "all";
        }

        model.addAttribute("bookings", bookingService.findAll(tab.equals("all") ? null : tab.toUpperCase()));
        model.addAttribute("tab", tab);
        model.addAttribute("allCount", bookingService.count());
        model.addAttribute("pendingCount", bookingService.countByStatus("PENDING"));
        model.addAttribute("confirmedCount", bookingService.countByStatus("CONFIRMED"));
        model.addAttribute("cancelledCount", bookingService.countByStatus("CANCELLED"));
        return "admin/bookings";
    }

    @PostMapping("/bookings/{reference}/confirm")
    public String confirm(@PathVariable String reference, RedirectAttributes redirect) {
        try {
            bookingService.confirm(findBooking(reference));
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("pageError", e.getMessage());
        }
        return "redirect:/admin/bookings";
    }

    @PostMapping("/bookings/{reference}/cancel")
    public String cancel(@PathVariable String reference) {
        bookingService.cancel(findBooking(reference));
        return "redirect:/admin/bookings";
    }

    private Booking findBooking(String reference) {
        Booking booking = bookingService.findByReference(reference);
        if (booking == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return booking;
    }

}
