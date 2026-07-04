package com.foodshareapp.controller;

import com.foodshareapp.service.FoodDonationService;
import com.foodshareapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private FoodDonationService foodDonationService;

    @GetMapping("/admin")
    public String adminDashboard(Model model) {

        model.addAttribute("users", userService.totalUsers());
        model.addAttribute("donations", foodDonationService.totalDonations());
        model.addAttribute("available", foodDonationService.availableDonations());
        model.addAttribute("accepted", foodDonationService.acceptedDonations());

        return "admin_dashboard";
    }
}