package com.fastcars.model;

import jakarta.persistence.*;

// A vehicle brand such as Toyota. Each brand is one row in the "brands" table.
@Entity
@Table(name = "brands")
public class Brand {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // MySQL numbers the rows automatically
    private Long id;

    @Column(nullable = false, unique = true, length = 60)
    private String name;

    // JPA needs an empty constructor to create objects when it reads rows
    public Brand() { }

    public Brand(String name) {
        this.name = name;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}