
package com.fastcars.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.fastcars.model.Brand;
import com.fastcars.model.Testimonial;
import com.fastcars.model.Vehicle;
import com.fastcars.repository.BrandRepository;
import com.fastcars.repository.TestimonialRepository;
import com.fastcars.repository.UserRepository;
import com.fastcars.repository.VehicleRepository;
import com.fastcars.service.UserService;

// Runs once at startup and fills an empty database with sample data.
@Component
public class DataSeeder implements CommandLineRunner {

    private final BrandRepository brandRepository;
    private final VehicleRepository vehicleRepository;
    private final UserRepository userRepository;
    private final TestimonialRepository testimonialRepository;
    private final UserService userService;

    public DataSeeder(BrandRepository brandRepository, VehicleRepository vehicleRepository,
                      UserRepository userRepository, TestimonialRepository testimonialRepository,
                      UserService userService) {
        this.brandRepository = brandRepository;
        this.vehicleRepository = vehicleRepository;
        this.userRepository = userRepository;
        this.testimonialRepository = testimonialRepository;
        this.userService = userService;
    }

    @Override
    public void run(String... args) {
        seedUsers();
        seedFleet();
        seedTestimonials();
    }

    // Demo accounts. List these in the login credentials file you submit
    private void seedUsers() {
        if (userRepository.count() > 0) {
            return;
        }
        userService.register("FastCars Admin", "admin@fastcars.com", "Admin@123", "ADMIN");
        userService.register("Demo Customer", "customer@fastcars.com", "Customer@123", "CUSTOMER");
    }

    // Only fills an empty database, so restarting never creates duplicates
    private void seedFleet() {
        if (brandRepository.count() > 0) {
            return;
        }

        Brand toyota = brandRepository.save(new Brand("Toyota"));
        Brand honda = brandRepository.save(new Brand("Honda"));
        Brand bmw = brandRepository.save(new Brand("BMW"));
        Brand tesla = brandRepository.save(new Brand("Tesla"));
        Brand mercedes = brandRepository.save(new Brand("Mercedes-Benz"));

        vehicleRepository.save(new Vehicle("Toyota Corolla", toyota, "Economy", "Abuja", 5, 139, 9.6, "Automatic", 45000, "corolla.jpg",
            "Reliable, economical and easy to drive. A sensible choice for city trips and daily errands."));
        vehicleRepository.save(new Vehicle("Toyota Hiace", toyota, "Van", "Port Harcourt", 12, 149, 12.4, "Manual", 85000, "hiace.jpg",
            "Room for the whole group. Twelve seats for airport runs, events and long trips."));
        vehicleRepository.save(new Vehicle("Honda CR-V", honda, "SUV", "Port Harcourt", 5, 190, 7.8, "Automatic", 95000, "crv.jpg",
            "Comfortable and capable on any road. A roomy SUV for families and longer drives."));
        vehicleRepository.save(new Vehicle("BMW 5 Series", bmw, "Sedan", "Lagos", 5, 248, 6.1, "Automatic", 165000, "bmw-5-series.jpg",
            "A sharp, quick executive sedan. Smooth on long drives and polished enough for business."));
        vehicleRepository.save(new Vehicle("Tesla Model 3", tesla, "Luxury", "Lagos", 5, 283, 5.8, "Automatic", 190000, "model-3.jpg",
            "Quiet, quick and effortless to drive, with a clean minimalist cabin."));
        vehicleRepository.save(new Vehicle("Mercedes-Benz E-Class", mercedes, "Luxury", "Abuja", 5, 255, 6.4, "Automatic", 210000, "e-class.jpg",
            "Our wedding and corporate favourite. Massage seats, a hushed cabin and a presence that arrives before you do."));
    }

    // Only fills an empty table, so restarting never creates duplicates
    private void seedTestimonials() {
        if (testimonialRepository.count() > 0) {
            return;
        }
        testimonialRepository.save(new Testimonial("Ada Okafor", "Lagos", "Toyota Corolla", 5,
            "The car was spotless and the pickup at Victoria Island took under ten minutes. I booked two days ahead and everything matched the listing."));
        testimonialRepository.save(new Testimonial("Ibrahim Bello", "Abuja", "Toyota Highlander", 5,
            "Needed a bigger car for a family trip to Kaduna. Clear pricing, no surprise fees, and the team called to confirm the booking the same evening."));
        testimonialRepository.save(new Testimonial("Chidinma Eze", "Port Harcourt", "Honda Civic", 4,
            "Good car, clean interior and a full tank. Drop-off at the airport was quick. I'd rent from FastCars again for my next work trip."));
    }
}
