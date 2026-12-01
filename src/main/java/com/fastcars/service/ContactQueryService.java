package com.fastcars.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fastcars.model.ContactQuery;
import com.fastcars.repository.ContactQueryRepository;

@Service
public class ContactQueryService {

    private final ContactQueryRepository contactQueryRepository;

    public ContactQueryService(ContactQueryRepository contactQueryRepository) {
        this.contactQueryRepository = contactQueryRepository;
    }

    // Throws IllegalArgumentException with a readable message when something is wrong
    public void submit(String name, String email, String phone, String topic, String message) {
        name = clean(name);
        email = clean(email).toLowerCase();
        phone = clean(phone);
        message = clean(message);

        if (name.isEmpty() || message.isEmpty()) {
            throw new IllegalArgumentException("Please enter your name and a message.");
        }
        if (!SubscriberService.isValidEmail(email)) {
            throw new IllegalArgumentException("Please enter a valid email address.");
        }
        if (name.length() > 100 || phone.length() > 30) {
            throw new IllegalArgumentException("Your name or phone number is too long.");
        }
        if (message.length() > 2000) {
            throw new IllegalArgumentException("Your message must be 2000 characters or fewer.");
        }
        contactQueryRepository.save(new ContactQuery(name, email, phone, topic, message));
    }

    public List<ContactQuery> findAll() {
        return contactQueryRepository.findAllByOrderByCreatedAtDesc();
    }

    public long count() {
        return contactQueryRepository.count();
    }

    public long countNew() {
        return contactQueryRepository.countByStatus("NEW");
    }

    // NEW becomes READ and the other way round
    public void toggleRead(Long id) {
        contactQueryRepository.findById(id).ifPresent(q -> {
            q.setStatus(q.getStatus().equals("NEW") ? "READ" : "NEW");
            contactQueryRepository.save(q);
        });
    }

    public void delete(Long id) {
        contactQueryRepository.deleteById(id);
    }

    private String clean(String text) {
        return (text == null) ? "" : text.trim();
    }
}