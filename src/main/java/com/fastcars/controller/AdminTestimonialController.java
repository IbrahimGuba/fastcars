package com.fastcars.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.fastcars.service.TestimonialService;

@Controller
@RequestMapping("/admin/testimonials")
public class AdminTestimonialController {

    private final TestimonialService testimonialService;

    public AdminTestimonialController(TestimonialService testimonialService) {
        this.testimonialService = testimonialService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("testimonials", testimonialService.findAllForAdmin());
        model.addAttribute("liveCount", testimonialService.countActive());
        return "admin/testimonials";
    }

    @PostMapping("/{id}/status")
    public String toggle(@PathVariable Long id) {
        testimonialService.toggle(id);
        return "redirect:/admin/testimonials";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        testimonialService.delete(id);
        return "redirect:/admin/testimonials";
    }
}