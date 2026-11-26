package com.fastcars.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import com.fastcars.model.Vehicle;
import com.fastcars.service.VehicleService;

// Fleet listing and single vehicle pages
@Controller
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // /cars, optionally /cars?city=Lagos&category=SUV sent by the homepage search bar
    @GetMapping("/cars")
    public String fleet(@RequestParam(defaultValue = "") String city,
                        @RequestParam(defaultValue = "") String category,
                        Model model) {
        model.addAttribute("vehicles", vehicleService.findAll());
        // Text for the "All cities · All categories" line
        model.addAttribute("city", city.isBlank() ? "All cities" : city);
        model.addAttribute("category", category.isBlank() ? "All categories" : category);
        return "cars";
    }

    // /cars/6 shows the vehicle with id 6. {id} is read into the id parameter
    @GetMapping("/cars/{id}")
    public String details(@PathVariable Long id, Model model) {
        Vehicle vehicle = vehicleService.findById(id);
        if (vehicle == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);   // shows a 404 page
        }
        model.addAttribute("vehicle", vehicle);
        model.addAttribute("moreVehicles", vehicleService.findOthers(id, 3));
        return "car-details";
    }
}