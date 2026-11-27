package com.fastcars.controller;

import com.fastcars.model.User;
import com.fastcars.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestParam;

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
    public String changePassword() {
        return "change-password";
    }
}