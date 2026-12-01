package com.fastcars.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.fastcars.service.SiteContentService;

@Controller
@RequestMapping("/admin/content")
public class AdminContentController {

    private final SiteContentService siteContentService;

    public AdminContentController(SiteContentService siteContentService) {
        this.siteContentService = siteContentService;
    }

    @GetMapping
    public String form(@RequestParam(required = false) String saved, Model model) {
        model.addAttribute("content", siteContentService.getAll());
        model.addAttribute("saved", saved != null);
        return "admin/content";
    }

    // The map holds every form field by name. The service picks out the five it knows
    @PostMapping
    public String save(@RequestParam Map<String, String> form) {
        siteContentService.save(form);
        return "redirect:/admin/content?saved";
    }
}