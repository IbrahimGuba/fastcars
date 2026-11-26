package com.fastcars.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.fastcars.service.TestimonialService;
import com.fastcars.service.VehicleService;

// Marks this class as a controller that returns webpage views
@Controller
public class HomeController {

    private final VehicleService vehicleService;
    private final TestimonialService testimonialService;

    // Spring creates the services and passes them in (constructor injection)
    public HomeController(VehicleService vehicleService, TestimonialService testimonialService) {
        this.vehicleService = vehicleService;
        this.testimonialService = testimonialService;
    }

    // Handles requests to the homepage
    @GetMapping("/")
    public String home(Model model) {
        // Anything added to the model is available in the template as ${name}
        model.addAttribute("vehicles", vehicleService.findAll());
        model.addAttribute("testimonials", testimonialService.findAll());
        return "home";   // templates/home.html
    }
}