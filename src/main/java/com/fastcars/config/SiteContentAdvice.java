package com.fastcars.config;

import java.util.Map;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.fastcars.service.SiteContentService;

// Makes the site texts available to every template as ${site['contactPhone']} and so on
@ControllerAdvice
public class SiteContentAdvice {

    private final SiteContentService siteContentService;

    public SiteContentAdvice(SiteContentService siteContentService) {
        this.siteContentService = siteContentService;
    }

    @ModelAttribute("site")
    public Map<String, String> site() {
        return siteContentService.getAll();
    }
}