package com.fastcars.model;

import java.util.Objects;

// What the Add/Edit brand form sends. It is not a database table
public record BrandForm(Long id, String name, String country, String logoUrl, String description, String status) {

    public static BrandForm blank() {
        return new BrandForm(null, "", "", "", "", "ACTIVE");
    }

    public static BrandForm of(Brand b) {
        return new BrandForm(b.getId(), b.getName(), Objects.requireNonNullElse(b.getCountry(), ""),
                Objects.requireNonNullElse(b.getLogoUrl(), ""), Objects.requireNonNullElse(b.getDescription(), ""),
                b.getStatus());
    }
}