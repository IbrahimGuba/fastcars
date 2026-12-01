package com.fastcars.model;

import java.util.Objects;

// What the Add/Edit vehicle form sends. Numbers are Integer/Double so an empty box becomes null, not an error
public record VehicleForm(Long id, String name, Long brandId, String category, String city, String transmission,
                          String fuel, Integer dailyRate, Integer seats, Integer horsepower, Double acceleration,
                          Integer topSpeed, String status, String image, String description, String features) {

    // The starting values of the "Add vehicle" form
    public static VehicleForm blank() {
        return new VehicleForm(null, "", null, "Economy", "Lagos", "Automatic", "Petrol",
                50000, 5, 150, 9.0, 120, "AVAILABLE", "", "", "");
    }

    public static VehicleForm of(Vehicle v) {
        return new VehicleForm(v.getId(), v.getName(), v.getBrand().getId(), v.getCategory(), v.getCity(),
                v.getTransmission(), Objects.requireNonNullElse(v.getFuel(), "Petrol"), v.getDailyRate(), v.getSeats(),
                v.getHorsepower(), v.getAcceleration(), v.getTopSpeed(), v.getStatus(),
                Objects.requireNonNullElse(v.getImage(), ""), Objects.requireNonNullElse(v.getDescription(), ""),
                Objects.requireNonNullElse(v.getFeatures(), ""));
    }
}