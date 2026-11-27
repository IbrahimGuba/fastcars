package com.fastcars.controller;

import com.fastcars.model.User;
import com.fastcars.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

// Login, registration, logout and the password pages
@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // ---- Login ----

    @GetMapping("/login")
    public String login(@RequestParam(required = false) String error,
                        @RequestParam(required = false) String registered, Model model) {
        if (error != null) {
            model.addAttribute("error", "Invalid email or password.");
        }
        model.addAttribute("registered", registered != null);
        return "login";
    }

    // The form field is called "username" but holds the email address
    @PostMapping("/login")
    public String doLogin(@RequestParam String username, @RequestParam String password,
                          HttpServletRequest request, HttpSession session) {
        User user = userService.authenticate(username.trim().toLowerCase(), password);
        if (user == null) {
            return "redirect:/login?error";
        }

        request.changeSessionId();                      // fresh session id after login, a standard safety step
        session.setAttribute("userId", user.getId());   // this is what "logged in" means

        // Go back to the page the visitor first asked for, if there was one
        String returnTo = (String) session.getAttribute("returnTo");
        session.removeAttribute("returnTo");
        return "redirect:" + (returnTo != null ? returnTo : "/");
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    // ---- Registration ----

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String doRegister(@RequestParam String fullName, @RequestParam String email,
                             @RequestParam String password, @RequestParam String confirmPassword,
                             Model model) {
        email = email.trim().toLowerCase();

        // The browser checks these too, but the server must never trust the browser
        String error = null;
        if (fullName.isBlank()) {
            error = "Please enter your full name.";
        } else if (password.length() < 8) {
            error = "Password must be at least 8 characters.";
        } else if (!password.equals(confirmPassword)) {
            error = "Passwords do not match.";
        } else if (userService.emailExists(email)) {
            error = "This email is already registered.";
        }

        if (error != null) {
            // Show the form again with the message and what was typed (never the password)
            model.addAttribute("error", error);
            model.addAttribute("fullName", fullName);
            model.addAttribute("email", email);
            return "register";
        }

        // The role is always CUSTOMER here. It must never come from the form
        userService.register(fullName.trim(), email, password, "CUSTOMER");
        return "redirect:/login?registered";
    }

    // ---- Password recovery pages (processing comes in the next slice) ----

    @GetMapping("/forgot-password")
    public String forgotPassword() {
        return "forgot-password";
    }

    @GetMapping("/reset-password")
    public String resetPassword(@RequestParam(required = false) String token, Model model) {
        model.addAttribute("token", token);
        return "reset-password";
    }
}