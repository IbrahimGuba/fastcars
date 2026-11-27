package com.fastcars.service;

import com.fastcars.model.User;
import com.fastcars.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

// Account logic: creating users and checking passwords
@Service
public class UserService {

    private final UserRepository userRepository;

    // Turns a password into a one-way hash. The real password is never stored
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    public User register(String fullName, String email, String password, String role) {
        return userRepository.save(new User(fullName, email, encoder.encode(password), role));
    }

    // Returns the user if the email and password are right, otherwise null
    public User authenticate(String email, String password) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user != null && encoder.matches(password, user.getPassword())) {
            return user;
        }
        return null;
    }

    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User save(User user) {
        return userRepository.save(user);
    }
}