package com.fastcars.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// Pages for a logged-in customer. Saving the profile and sending the reset email
// are POST handlers written by the backend team.
@Controller
public class AccountController {

    @GetMapping("/profile")
    public String profile() {
        return "profile";
    }

    @GetMapping("/change-password")
    public String changePassword() {
        return "change-password";
    }
}