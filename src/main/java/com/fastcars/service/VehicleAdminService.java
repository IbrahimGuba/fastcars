package com.fastcars.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.fastcars.model.Brand;
import com.fastcars.model.Vehicle;
import com.fastcars.model.VehicleForm;
import com.fastcars.repository.BookingRepository;
import com.fastcars.repository.BrandRepository;
import com.fastcars.repository.VehicleRepository;

// Owner-side vehicle management (sees every vehicle, including those in the workshop)
@Service
public class VehicleAdminService {

    private final VehicleRepository vehicleRepository;
    private final BrandRepository brandRepository;
    private final BookingRepository bookingRepository;

    public VehicleAdminService(VehicleRepository vehicleRepository, BrandRepository brandRepository,
                               BookingRepository bookingRepository) {
        this.vehicleRepository = vehicleRepository;
        this.brandRepository = brandRepository;
        this.bookingRepository = bookingRepository;
    }

    public List<Vehicle> findAll() {
        return vehicleRepository.findAll(Sort.by("id"));
    }

    public Vehicle findById(Long id) {
        return vehicleRepository.findById(id).orElse(null);
    }

    // Creates a vehicle when form.id() is null, otherwise updates that vehicle
    public void save(VehicleForm f) {
        String name = (f.name() == null) ? "" : f.name().trim();
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Please enter the vehicle name.");
        }

        Brand brand = (f.brandId() == null) ? null : brandRepository.findById(f.brandId()).orElse(null);
        if (brand == null) {
            throw new IllegalArgumentException("Please choose a brand.");
        }

        if (f.dailyRate() == null || f.dailyRate() < 1 || f.seats() == null || f.seats() < 1
                || f.horsepower() == null || f.acceleration() == null || f.topSpeed() == null) {
            throw new IllegalArgumentException("Please fill in the rate, seats, horsepower, 0-60 and top speed with valid numbers.");
        }

        String image = clean(f.image());
        String description = clean(f.description());
        String features = clean(f.features());
        if (description.length() > 1000) {
            throw new IllegalArgumentException("The description must be 1000 characters or fewer.");
        }
        if (features.length() > 500) {
            throw new IllegalArgumentException("The features must be 500 characters or fewer.");
        }

        Vehicle vehicle;
        if (f.id() == null) {
            vehicle = new Vehicle(name, brand, f.category(), f.city(), f.seats(), f.horsepower(),
                    f.acceleration(), f.transmission(), f.dailyRate(), image, description);
        } else {
            vehicle = findById(f.id());
            if (vehicle == null) {
                throw new IllegalArgumentException("Vehicle not found.");
            }
            vehicle.setName(name);
            vehicle.setBrand(brand);
            vehicle.setCategory(f.category());
            vehicle.setCity(f.city());
            vehicle.setSeats(f.seats());
            vehicle.setHorsepower(f.horsepower());
            vehicle.setAcceleration(f.acceleration());
            vehicle.setTransmission(f.transmission());
            vehicle.setDailyRate(f.dailyRate());
            vehicle.setImage(image);
            vehicle.setDescription(description);
        }

        // These are the same for a new and an existing vehicle
        vehicle.setFuel(f.fuel());
        vehicle.setTopSpeed(f.topSpeed());
        vehicle.setFeatures(features);
        vehicle.setStatus("MAINTENANCE".equals(f.status()) ? "MAINTENANCE" : "AVAILABLE");
        vehicleRepository.save(vehicle);
    }

    // AVAILABLE shows the car to customers. MAINTENANCE hides it ("send to workshop")
    public void setStatus(Long id, String status) {
        Vehicle vehicle = findById(id);
        if (vehicle != null) {
            vehicle.setStatus("MAINTENANCE".equals(status) ? "MAINTENANCE" : "AVAILABLE");
            vehicleRepository.save(vehicle);
        }
    }

    public void delete(Long id) {
        Vehicle vehicle = findById(id);
        if (vehicle == null) {
            return;
        }
        if (bookingRepository.existsByVehicle(vehicle)) {
            throw new IllegalArgumentException(vehicle.getName() + " has bookings, so it cannot be removed. Send it to the workshop instead.");
        }
        vehicleRepository.delete(vehicle);
    }

    private String clean(String text) {
        return (text == null) ? "" : text.trim();
    }
}