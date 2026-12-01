package com.fastcars.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.fastcars.model.Brand;
import com.fastcars.repository.BrandRepository;
import com.fastcars.repository.VehicleRepository;

// Owner-side brand management. Errors are thrown as IllegalArgumentException with a readable message
@Service
public class BrandService {

    private final BrandRepository brandRepository;
    private final VehicleRepository vehicleRepository;

    public BrandService(BrandRepository brandRepository, VehicleRepository vehicleRepository) {
        this.brandRepository = brandRepository;
        this.vehicleRepository = vehicleRepository;
    }

    public List<Brand> findAll() {
        return brandRepository.findAll(Sort.by("name"));
    }

    public Brand findById(Long id) {
        return brandRepository.findById(id).orElse(null);
    }

    public long countVehicles(Brand brand) {
        return vehicleRepository.countByBrand(brand);
    }

    // Creates a brand when id is null, otherwise updates that brand
    public void save(Long id, String name, String country, String logoUrl, String description, String status) {
        name = (name == null) ? "" : name.trim();
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Please enter the brand name.");
        }

        Brand brand = (id == null) ? new Brand(name) : findById(id);
        if (brand == null) {
            throw new IllegalArgumentException("Brand not found.");
        }

        boolean nameChanged = (id == null) || !brand.getName().equalsIgnoreCase(name);
        if (nameChanged && brandRepository.existsByNameIgnoreCase(name)) {
            throw new IllegalArgumentException("A brand called " + name + " already exists.");
        }

        brand.setName(name);
        brand.setCountry(clean(country));
        brand.setLogoUrl(clean(logoUrl));
        brand.setDescription(clean(description));
        brand.setStatus("ARCHIVED".equals(status) ? "ARCHIVED" : "ACTIVE");
        brandRepository.save(brand);
    }

    public void setStatus(Long id, String status) {
        Brand brand = findById(id);
        if (brand != null) {
            brand.setStatus("ARCHIVED".equals(status) ? "ARCHIVED" : "ACTIVE");
            brandRepository.save(brand);
        }
    }

    public void delete(Long id) {
        Brand brand = findById(id);
        if (brand == null) {
            return;
        }
        if (countVehicles(brand) > 0) {
            throw new IllegalArgumentException(brand.getName() + " still has vehicles, so it cannot be removed. Archive it instead.");
        }
        brandRepository.delete(brand);
    }

    private String clean(String text) {
        return (text == null) ? "" : text.trim();
    }
}