package com.fastcars.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.fastcars.model.Testimonial;
import com.fastcars.model.User;
import com.fastcars.repository.TestimonialRepository;

@Service
public class TestimonialService {

    private final TestimonialRepository testimonialRepository;

    public TestimonialService(TestimonialRepository testimonialRepository) {
        this.testimonialRepository = testimonialRepository;
    }

    // The reviews shown on the public site: only the active ones
    public List<Testimonial> findAll() {
        return testimonialRepository.findByStatusOrderByIdAsc("ACTIVE");
    }

    // The owner sees every review, active or not
    public List<Testimonial> findAllForAdmin() {
        return testimonialRepository.findAll(Sort.by("id"));
    }

    public long countActive() {
        return testimonialRepository.countByStatus("ACTIVE");
    }

    // Active becomes inactive and the other way round
    public void toggle(Long id) {
        testimonialRepository.findById(id).ifPresent(t -> {
            t.setStatus(t.getStatus().equals("ACTIVE") ? "INACTIVE" : "ACTIVE");
            testimonialRepository.save(t);
        });
    }

    // A review from the public form. It stays INACTIVE until the owner activates it
    public void submit(User user, String author, String city, String car, Integer rating, String text, String email) {
        author = clean(author);
        city = clean(city);
        car = clean(car);
        text = clean(text);
        email = clean(email).toLowerCase();

        if (author.isEmpty() || city.isEmpty() || text.isEmpty()) {
            throw new IllegalArgumentException("Please fill in your name, city and review.");
        }
        if (rating == null || rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Please choose a rating from 1 to 5 stars.");
        }
        if (author.length() > 100 || city.length() > 100 || car.length() > 100) {
            throw new IllegalArgumentException("Your name, city or car is too long.");
        }
        if (text.length() > 1000) {
            throw new IllegalArgumentException("Your review must be 1000 characters or fewer.");
        }
        if (!email.isEmpty() && !SubscriberService.isValidEmail(email)) {
            throw new IllegalArgumentException("Please enter a valid email address, or leave it empty.");
        }

        Testimonial testimonial = new Testimonial(author, city, car, rating, text);
        testimonial.setUser(user);
        testimonial.setEmail(email);
        testimonial.setStatus("INACTIVE");   // waits for the owner to activate it
        testimonialRepository.save(testimonial);
    }

    private String clean(String text) {
        return (text == null) ? "" : text.trim();
    }

    public void delete(Long id) {
        testimonialRepository.deleteById(id);
    }
}