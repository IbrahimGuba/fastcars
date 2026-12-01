
package com.fastcars.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fastcars.model.Subscriber;
import com.fastcars.repository.SubscriberRepository;

@Service
public class SubscriberService {

    private final SubscriberRepository subscriberRepository;

    public SubscriberService(SubscriberRepository subscriberRepository) {
        this.subscriberRepository = subscriberRepository;
    }

    // Throws IllegalArgumentException with a readable message when the email cannot be saved
    public void subscribe(String email) {
        email = email.trim().toLowerCase();

        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Please enter a valid email address.");
        }
        if (subscriberRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("This email is already subscribed.");
        }
        subscriberRepository.save(new Subscriber(email));
    }

    // Something@something.something with no spaces, at most 150 characters
    public static boolean isValidEmail(String email) {
        return email.length() <= 150 && email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+");
    }

    public List<Subscriber> findAll() {
        return subscriberRepository.findAllByOrderByCreatedAtDesc();
    }

    public long count() {
        return subscriberRepository.count();
    }

    public void delete(Long id) {
        subscriberRepository.deleteById(id);
    }
}
