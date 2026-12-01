package com.fastcars.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.fastcars.model.User;
import com.fastcars.repository.UserRepository;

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
    
    // Used by the change-password page to check the "current password" field
    public boolean passwordMatches(User user, String rawPassword) {
        return encoder.matches(rawPassword, user.getPassword());
    }

    public void changePassword(User user, String newPassword) {
        user.setPassword(encoder.encode(newPassword));
        userRepository.save(user);
    }

    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public long count() {
        return userRepository.count();
    }

        public List<User> findAll() {
        return userRepository.findAll(Sort.by("id"));
    }

    // Returns a message describing the first problem with a password change, or null when all is fine
    public String checkPasswordChange(User user, String current, String newPassword, String confirm) {
        if (!passwordMatches(user, current)) {
            return "Your current password is incorrect.";
        }
        if (newPassword.length() < 8) {
            return "The new password must be at least 8 characters.";
        }
        if (!newPassword.equals(confirm)) {
            return "The new passwords do not match.";
        }
        if (newPassword.equals(current)) {
            return "The new password must be different from the current one.";
        }
        return null;
    }
}