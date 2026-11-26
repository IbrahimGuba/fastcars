package com.fastcars.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.fastcars.model.Vehicle;

// Provides vehicle data to the controllers.
// TEMPORARY: the list below is sample data. It will be replaced by database queries.
@Service
public class VehicleService {

    private final List<Vehicle> vehicles = List.of(
        new Vehicle(1L, "Toyota Corolla", "Toyota", "Economy", "Abuja", 5, 139, 9.6, "Automatic", 45000, "corolla.jpg",
            "Reliable, economical and easy to drive. A sensible choice for city trips and daily errands."),
        new Vehicle(2L, "Toyota Hiace", "Toyota", "Van", "Port Harcourt", 12, 149, 12.4, "Manual", 85000, "hiace.jpg",
            "Room for the whole group. Twelve seats for airport runs, events and long trips."),
        new Vehicle(3L, "Honda CR-V", "Honda", "SUV", "Port Harcourt", 5, 190, 7.8, "Automatic", 95000, "crv.jpg",
            "Comfortable and capable on any road. A roomy SUV for families and longer drives."),
        new Vehicle(4L, "BMW 5 Series", "BMW", "Sedan", "Lagos", 5, 248, 6.1, "Automatic", 165000, "bmw-5-series.jpg",
            "A sharp, quick executive sedan. Smooth on long drives and polished enough for business."),
        new Vehicle(5L, "Tesla Model 3", "Tesla", "Luxury", "Lagos", 5, 283, 5.8, "Automatic", 190000, "model-3.jpg",
            "Quiet, quick and effortless to drive, with a clean minimalist cabin."),
        new Vehicle(6L, "Mercedes-Benz E-Class", "Mercedes-Benz", "Luxury", "Abuja", 5, 255, 6.4, "Automatic", 210000, "e-class.jpg",
            "Our wedding and corporate favourite. Massage seats, a hushed cabin and a presence that arrives before you do.")
    );

    public List<Vehicle> findAll() {
        return vehicles;
    }

    // Returns the vehicle with this id, or null if there is none
    public Vehicle findById(Long id) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getId().equals(id)) {
                return vehicle;
            }
        }
        return null;
    }

    // Up to "limit" vehicles other than the given one (for "More vehicles")
    public List<Vehicle> findOthers(Long id, int limit) {
        List<Vehicle> others = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (!vehicle.getId().equals(id) && others.size() < limit) {
                others.add(vehicle);
            }
        }
        return others;
    }
}