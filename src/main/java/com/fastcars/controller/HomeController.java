
package com.fastcars.controller;

// Import the Spring MVC annotations
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// Marks this class as a controller that returns webpage views
@Controller
public class HomeController {

    // Handles requests to the application's homepage
    @GetMapping("/")
    public String home() {

        // Return the name of the Thymeleaf template
        return "home";
    }
}
