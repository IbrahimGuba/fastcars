package com.fastcars.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.fastcars.model.User;
import com.fastcars.service.UserService;

@Controller
@RequestMapping("/admin")
public class AdminUserController {

    private final UserService userService;

    public AdminUserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userService.findAll());
        return "admin/users";
    }

    @GetMapping("/account")
    public String account(@RequestParam(required = false) String changed, Model model) {
        model.addAttribute("changed", changed != null);
        return "admin/account";
    }

    @PostMapping("/account")
    public String savePassword(@RequestAttribute("currentUser") User user,
                               @RequestParam String currentPassword, @RequestParam String newPassword,
                               @RequestParam String confirmPassword, Model model) {
        String error = userService.checkPasswordChange(user, currentPassword, newPassword, confirmPassword);
        if (error != null) {
            model.addAttribute("error", error);
            return "admin/account";
        }

        userService.changePassword(user, newPassword);
        return "redirect:/admin/account?changed";
    }
}