package com.fastcars.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import com.fastcars.model.User;
import com.fastcars.service.ContactQueryService;

@Controller
public class ContactController {

    // The "What's it about" choices. The first one is the default
    private static final List<String> TOPICS =
            List.of("General enquiry", "Booking question", "Car availability", "Something else");

    private final ContactQueryService contactQueryService;

    public ContactController(ContactQueryService contactQueryService) {
        this.contactQueryService = contactQueryService;
    }

    // ---- Public contact page ----

    // currentUser is empty for guests, so it is optional here
    @GetMapping("/contact")
    public String contact(@RequestParam(required = false) String sent,
                          @RequestAttribute(value = "currentUser", required = false) User user, Model model) {
        if (user != null) {   // logged-in visitors get their details filled in
            model.addAttribute("name", user.getFullName());
            model.addAttribute("email", user.getEmail());
            model.addAttribute("phone", user.getPhone());
        }
        model.addAttribute("sent", sent != null);
        model.addAttribute("topics", TOPICS);
        return "contact";
    }

    @PostMapping("/contact")
    public String send(@RequestParam String name, @RequestParam String email,
                       @RequestParam(defaultValue = "") String phone,
                       @RequestParam(defaultValue = "") String topic, @RequestParam String message,
                       Model model) {
        if (!TOPICS.contains(topic)) {
            topic = TOPICS.get(0);
        }
        try {
            contactQueryService.submit(name, email, phone, topic, message);
            return "redirect:/contact?sent";
        } catch (IllegalArgumentException e) {
            // Show the form again with the error and what was typed
            model.addAttribute("error", e.getMessage());
            model.addAttribute("name", name);
            model.addAttribute("email", email);
            model.addAttribute("phone", phone);
            model.addAttribute("topic", topic);
            model.addAttribute("message", message);
            model.addAttribute("topics", TOPICS);
            return "contact";
        }
    }

    // ---- Admin: Queries ----

    @GetMapping("/admin/queries")
    public String queries(Model model) {
        model.addAttribute("queries", contactQueryService.findAll());
        model.addAttribute("newCount", contactQueryService.countNew());
        return "admin/queries";
    }

    @PostMapping("/admin/queries/{id}/status")
    public String toggleRead(@PathVariable Long id) {
        contactQueryService.toggleRead(id);
        return "redirect:/admin/queries";
    }

    @PostMapping("/admin/queries/{id}/delete")
    public String delete(@PathVariable Long id) {
        contactQueryService.delete(id);
        return "redirect:/admin/queries";
    }
}