package com.fastcars.controller;

import java.net.URI;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fastcars.service.SubscriberService;

@Controller
public class SubscriberController {

    private final SubscriberService subscriberService;

    public SubscriberController(SubscriberService subscriberService) {
        this.subscriberService = subscriberService;
    }

    // The footer newsletter form, on every page
    @PostMapping("/subscribe")
    public String subscribe(@RequestParam String email,
                            @RequestHeader(value = "Referer", required = false) String referer,
                            RedirectAttributes redirect) {
        try {
            subscriberService.subscribe(email);
            redirect.addFlashAttribute("subscribeMessage", "Thanks, you are subscribed.");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("subscribeError", e.getMessage());
        }
        // Back to the page the visitor was on, scrolled to the footer form
        return "redirect:" + backTo(referer) + "#subscribe";
    }

    @GetMapping("/admin/subscribers")
    public String list(Model model) {
        model.addAttribute("subscribers", subscriberService.findAll());
        return "admin/subscribers";
    }

    @PostMapping("/admin/subscribers/{id}/delete")
    public String delete(@PathVariable Long id) {
        subscriberService.delete(id);
        return "redirect:/admin/subscribers";
    }

    // Keeps only the path and query of the Referer, so a forged header can never send visitors to another site
    private String backTo(String referer) {
        if (referer == null) {
            return "/";
        }
        try {
            URI uri = URI.create(referer);
            String path = (uri.getRawPath() == null || uri.getRawPath().isEmpty()) ? "/" : uri.getRawPath();
            if (path.startsWith("//")) {
                return "/";
            }
            return (uri.getRawQuery() == null) ? path : path + "?" + uri.getRawQuery();
        } catch (IllegalArgumentException e) {
            return "/";
        }
    }
}