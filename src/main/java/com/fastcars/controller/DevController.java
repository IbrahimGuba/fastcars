package com.fastcars.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpSession;

// TEMPORARY: lets you preview the logged-in header before real login exists.
// Visit /dev/login or /dev/logout. DELETE this file when authentication is built.
@Controller
public class DevController {

    @GetMapping("/dev/login")
    public String login(HttpSession session) {
        session.setAttribute("user", Map.of("name", "Ibrahim Guba", "email", "ibrahim@example.com", "admin", true));
        return "redirect:/";
    }

    @GetMapping("/dev/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}