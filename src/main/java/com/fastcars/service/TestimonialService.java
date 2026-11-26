package com.fastcars.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fastcars.model.Testimonial;

// TEMPORARY sample reviews. Later these come from the database (active testimonials only).
@Service
public class TestimonialService {

    private final List<Testimonial> testimonials = List.of(
        new Testimonial("Ada Okafor", "Lagos", 5,
            "The car was spotless and the pickup at Victoria Island took under ten minutes. I booked two days ahead and everything matched the listing."),
        new Testimonial("Ibrahim Bello", "Abuja", 5,
            "Needed a bigger car for a family trip to Kaduna. Clear pricing, no surprise fees, and the team called to confirm the booking the same evening."),
        new Testimonial("Chidinma Eze", "Port Harcourt", 4,
            "Good car, clean interior and a full tank. Drop-off at the airport was quick. I'd rent from FastCars again for my next work trip.")
    );

    public List<Testimonial> findAll() {
        return testimonials;
    }
}