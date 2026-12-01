package com.fastcars.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// A customer review. Only ACTIVE reviews are shown on the public site.
@Entity
@Table(name = "testimonials")
public class Testimonial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String author;

    @Column(length = 100)
    private String city;

    // The car they rented, typed as free text
    @Column(length = 100)
    private String car;

    private int rating;   // 1 to 5

    // "text" is a database keyword, so the column has its own name
    @Column(name = "review_text", nullable = false, length = 1000)
    private String text;

    @Column(nullable = false, length = 20)
    private String status = "ACTIVE";   // ACTIVE or INACTIVE

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Testimonial() { }

    public Testimonial(String author, String city, String car, int rating, String text) {
        this.author = author;
        this.city = city;
        this.car = car;
        this.rating = rating;
        this.text = text;
    }

    // Who wrote it. Empty for the sample reviews
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Optional. Never shown on the public site
    @Column(length = 150)
    private String email;

    public void setUser(User user) { this.user = user; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Long getId() { return id; }
    public String getAuthor() { return author; }
    public String getCity() { return city; }
    public String getCar() { return car; }
    public int getRating() { return rating; }
    public String getText() { return text; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}