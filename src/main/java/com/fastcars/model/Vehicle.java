package com.fastcars.model;

// A rental car. Plain Java class for now; it becomes a database entity later.
public class Vehicle {

    private Long id;
    private String name;
    private String brand;
    private String category;      // Economy, Sedan, SUV, Luxury or Van
    private String city;
    private int seats;
    private int horsepower;
    private double acceleration;  // 0-100 km/h, in seconds
    private String transmission;  // Automatic or Manual
    private int dailyRate;        // in naira
    private String image;         // file name inside static/images/cars
    private String description;

    // Creates a vehicle with all its details at once
    public Vehicle(Long id, String name, String brand, String category, String city,
                   int seats, int horsepower, double acceleration, String transmission,
                   int dailyRate, String image, String description) {
        this.id = id;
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

    // Getters: Thymeleaf reads vehicle.name by calling getName()
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getBrand() { return brand; }
    public String getCategory() { return category; }
    public String getCity() { return city; }
    public int getSeats() { return seats; }
    public int getHorsepower() { return horsepower; }
    public double getAcceleration() { return acceleration; }
    public String getTransmission() { return transmission; }
    public int getDailyRate() { return dailyRate; }
    public String getImage() { return image; }
    public String getDescription() { return description; }
}