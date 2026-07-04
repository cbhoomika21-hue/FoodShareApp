package com.foodshareapp.controller;

import com.foodshareapp.entity.User;
import com.foodshareapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/saveUser")
    public String saveUser(User user) {
        userService.saveUser(user);
        return "success";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            Model model) {

        User user = userService.login(email, password);

        if (user == null) {
            model.addAttribute("msg", "Invalid Login");
            return "login";
        }

        if (user.getRole().equalsIgnoreCase("HOTEL")) {
            return "hotel_dashboard";
        }

        if (user.getRole().equalsIgnoreCase("NGO")) {
            return "ngo_dashboard";
        }

        return "admin_dashboard";
    }

    @GetMapping("/hotel_dashboard")
    public String hotelDashboard() {
        return "hotel_dashboard";
    }

    @GetMapping("/ngo_dashboard")
    public String ngoDashboard() {
        return "ngo_dashboard";
    }

    @GetMapping("/admin_dashboard")
    public String adminDashboard() {
        return "admin_dashboard";
    }

    @GetMapping("/viewUsers")
    public String viewUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "view_users";
    }
}