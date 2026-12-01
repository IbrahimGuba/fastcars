package com.fastcars.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// A rental car. Each vehicle is one row in the "vehicles" table.
@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    // Foreign key: the vehicles table gets a brand_id column that points at brands.id
    @ManyToOne(optional = false)
    @JoinColumn(name = "brand_id")
    private Brand brand;

    @Column(nullable = false, length = 20)
    private String category;      // Economy, Sedan, SUV, Luxury or Van

    @Column(nullable = false, length = 60)
    private String city;

    private int seats;
    private int horsepower;
    private double acceleration;  // 0-100 km/h, in seconds

    @Column(nullable = false, length = 20)
    private String transmission;  // Automatic or Manual

    private int dailyRate;        // in naira

    private String image;         // file name inside static/images/cars

    @Column(length = 1000)
    private String description;

    // AVAILABLE cars are shown to customers. MAINTENANCE ("send to workshop") cars are hidden
    @Column(nullable = false, length = 20)
    private String status = "AVAILABLE";

    public Vehicle() { }

    public Vehicle(String name, Brand brand, String category, String city, int seats, int horsepower,
                   double acceleration, String transmission, int dailyRate, String image, String description) {
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.city = city;
        this.seats = seats;
        this.horsepower = horsepower;
        this.acceleration = acceleration;
        this.transmission = transmission;
        this.dailyRate = dailyRate;
        this.image = image;
        this.description = description;
    }

        // Fuel type shown in the admin form. The default also fills vehicles that already exist
    @Column(columnDefinition = "varchar(20) default 'Petrol'")
    private String fuel = "Petrol";

    private Integer topSpeed;      // in mph

    @Column(length = 500)
    private String features;       // comma separated, like "Air conditioning, Bluetooth"

    public String getFuel() { return fuel; }
    public void setFuel(String fuel) { this.fuel = fuel; }
    public Integer getTopSpeed() { return topSpeed; }
    public void setTopSpeed(Integer topSpeed) { this.topSpeed = topSpeed; }
    public String getFeatures() { return features; }
    public void setFeatures(String features) { this.features = features; }

    // Templates use v.imageUrl. A full web address is used as it is; a file name points into /images/cars/
    public String getImageUrl() {
        if (image == null || image.isBlank()) {
            return "";
        }
        return image.startsWith("http") ? image : "/images/cars/" + image;
    }

    // Getters are read by the templates, setters will be used by the admin forms
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Brand getBrand() { return brand; }
    public void setBrand(Brand brand) { this.brand = brand; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
    public int getHorsepower() { return horsepower; }
    public void setHorsepower(int horsepower) { this.horsepower = horsepower; }
    public double getAcceleration() { return acceleration; }
    public void setAcceleration(double acceleration) { this.acceleration = acceleration; }
    public String getTransmission() { return transmission; }
    public void setTransmission(String transmission) { this.transmission = transmission; }
    public int getDailyRate() { return dailyRate; }
    public void setDailyRate(int dailyRate) { this.dailyRate = dailyRate; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}