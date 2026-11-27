package com.fastcars.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.fastcars.model.Vehicle;
import com.fastcars.repository.VehicleRepository;

// Vehicle logic for the customer pages. Reads from the database through the repository.
@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // Cars customers can book, cheapest first
    public List<Vehicle> findAll() {
        return vehicleRepository.findByStatusOrderByDailyRateAsc("AVAILABLE");
    }

    // Returns the vehicle if customers may see it, otherwise null
    public Vehicle findById(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id).orElse(null);
        if (vehicle != null && vehicle.getStatus().equals("AVAILABLE")) {
            return vehicle;
        }
        return null;
    }

    // Up to "limit" available vehicles other than the given one (for "More vehicles")
    public List<Vehicle> findOthers(Long id, int limit) {
        List<Vehicle> others = new ArrayList<>();
        for (Vehicle vehicle : findAll()) {
            if (!vehicle.getId().equals(id) && others.size() < limit) {
                others.add(vehicle);
            }
        }
        return others;
    }
}