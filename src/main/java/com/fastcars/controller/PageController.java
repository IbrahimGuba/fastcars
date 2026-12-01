package com.fastcars.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// Pages that are only text
@Controller
public class PageController {

    @GetMapping("/about")
    public String about() {
        return "about";
    }
}