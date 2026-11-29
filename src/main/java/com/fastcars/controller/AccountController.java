package com.fastcars.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import com.fastcars.model.User;
import com.fastcars.service.UserService;

// Pages for a logged-in customer (AuthInterceptor guarantees they are logged in)
@Controller
public class AccountController {

    private final UserService userService;

    public AccountController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/profile")
    public String profile(@RequestParam(required = false) String saved, Model model) {
        model.addAttribute("saved", saved != null);
        return "profile";
    }

    // currentUser was put on the request by AuthInterceptor
    @PostMapping("/profile")
    public String saveProfile(@RequestAttribute("currentUser") User user,
                              @RequestParam String fullName, @RequestParam String phone,
                              @RequestParam String address) {
        user.setFullName(fullName.trim());
        user.setPhone(phone.trim());
        user.setAddress(address.trim());
        userService.save(user);
        return "redirect:/profile?saved";   // redirect so a refresh does not resubmit the form
    }

    @GetMapping("/change-password")
    public String changePassword(@RequestParam(required = false) String changed, Model model) {
        model.addAttribute("changed", changed != null);
        return "change-password";
    }

    @PostMapping("/change-password")
    public String savePassword(@RequestAttribute("currentUser") User user,
                               @RequestParam String currentPassword, @RequestParam String newPassword,
                               @RequestParam String confirmPassword, Model model) {
        String error = null;
        if (!userService.passwordMatches(user, currentPassword)) {
            error = "Your current password is incorrect.";
        } else if (newPassword.length() < 8) {
            error = "The new password must be at least 8 characters.";
        } else if (!newPassword.equals(confirmPassword)) {
            error = "The new passwords do not match.";
        } else if (newPassword.equals(currentPassword)) {
            error = "The new password must be different from the current one.";
        }

        if (error != null) {
            model.addAttribute("error", error);
            model.addAttribute("changed", false);
            return "change-password";
        }

        userService.changePassword(user, newPassword);
        return "redirect:/change-password?changed";
    }
}