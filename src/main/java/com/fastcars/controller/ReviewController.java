package com.fastcars.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import com.fastcars.model.User;
import com.fastcars.service.TestimonialService;

// The public Reviews page: live reviews plus the form to add your own
@Controller
public class ReviewController {

    private final TestimonialService testimonialService;

    public ReviewController(TestimonialService testimonialService) {
        this.testimonialService = testimonialService;
    }

    @GetMapping("/reviews")
    public String reviews(@RequestParam(required = false) String submitted, Model model) {
        model.addAttribute("submitted", submitted != null);
        model.addAttribute("testimonials", testimonialService.findAll());
        return "reviews";
    }

    // Only logged-in customers can write a review
    @PostMapping("/reviews")
    public String submit(@RequestAttribute(value = "currentUser", required = false) User user,
                         @RequestParam String author, @RequestParam String city,
                         @RequestParam(defaultValue = "") String car, @RequestParam(required = false) Integer rating,
                         @RequestParam String text, @RequestParam(defaultValue = "") String email, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        try {
            testimonialService.submit(user, author, city, car, rating, text, email);
            return "redirect:/reviews?submitted";
        } catch (IllegalArgumentException e) {
            // Show the page again with the error and what was typed
            model.addAttribute("error", e.getMessage());
            model.addAttribute("author", author);
            model.addAttribute("city", city);
            model.addAttribute("car", car);
            model.addAttribute("rating", rating);
            model.addAttribute("text", text);
            model.addAttribute("email", email);
            model.addAttribute("testimonials", testimonialService.findAll());
            return "reviews";
        }
    }
}