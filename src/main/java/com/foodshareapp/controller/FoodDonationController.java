package com.foodshareapp.controller;

import com.foodshareapp.entity.FoodDonation;
import com.foodshareapp.service.FoodDonationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FoodDonationController {

    @Autowired
    private FoodDonationService foodDonationService;

    @GetMapping("/addFood")
    public String addFoodPage() {
        return "add_food";
    }

    @PostMapping("/saveFood")
    public String saveFood(FoodDonation foodDonation) {

        foodDonation.setStatus("Available");
        foodDonationService.saveFood(foodDonation);

        return "food_success";
    }

    @GetMapping("/availableFood")
    public String availableFood(Model model) {

        model.addAttribute("foods", foodDonationService.getAvailableFood());

        return "available_food";
    }

    @GetMapping("/acceptFood/{id}")
    public String acceptFood(@PathVariable Long id) {

        foodDonationService.acceptFood(id);

        return "redirect:/availableFood";
    }

    @GetMapping("/allFood")
    public String allFood(Model model) {

        model.addAttribute("foods", foodDonationService.getAllFood());

        return "all_food";
    }

    @GetMapping("/deleteFood/{id}")
    public String deleteFood(@PathVariable Long id) {

        foodDonationService.deleteFood(id);

        return "redirect:/allFood";
    }

    @GetMapping("/searchFood")
    public String searchFood(@RequestParam String location, Model model) {

        model.addAttribute("foods",
                foodDonationService.searchFood(location));

        return "available_food";
    }
    @GetMapping("/editFood/{id}")
    public String editFood(@PathVariable Long id, Model model){

        model.addAttribute("food",
                foodDonationService.getFoodById(id));

        return "edit_food";
    }

    @PostMapping("/updateFood")
    public String updateFood(FoodDonation foodDonation){

        foodDonationService.updateFood(foodDonation);

        return "redirect:/allFood";
    }
}