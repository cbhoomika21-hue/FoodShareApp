package com.foodshareapp.service;

import com.foodshareapp.entity.FoodDonation;
import com.foodshareapp.repository.FoodDonationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodDonationService {

    @Autowired
    private FoodDonationRepository repository;

    public FoodDonation saveFood(FoodDonation foodDonation) {

        String name = foodDonation.getFoodName().toLowerCase().trim();

        if (name.contains("dosa")) {
            foodDonation.setImageUrl("/images/dosa.jpg");
        } else if (name.contains("idli")) {
            foodDonation.setImageUrl("/images/idli.jpg");
        } else if (name.contains("biryani")) {
            foodDonation.setImageUrl("/images/biryani.jpg");
        } else if (name.contains("pizza")) {
            foodDonation.setImageUrl("/images/pizza.jpg");
        } else if (name.contains("burger")) {
            foodDonation.setImageUrl("/images/burger.jpg");
        } else if (name.contains("rice")) {
            foodDonation.setImageUrl("/images/rice.jpg");
        } else if (name.contains("pulav")) {
            foodDonation.setImageUrl("/images/rice.jpg");
        } else if (name.contains("poori")) {
            foodDonation.setImageUrl("/images/food.jpg");
        } else {
            foodDonation.setImageUrl("/images/food.jpg");
        }

        return repository.save(foodDonation);
    }

    public List<FoodDonation> getAvailableFood() {
        return repository.findByStatus("Available");
    }

    public void acceptFood(Long id) {
        FoodDonation food = repository.findById(id).orElse(null);

        if (food != null) {
            food.setStatus("Accepted");
            repository.save(food);
        }
    }

    public List<FoodDonation> getAllFood() {
        return repository.findAll();
    }

    public void deleteFood(Long id) {
        repository.deleteById(id);
    }

    public long totalDonations() {
        return repository.count();
    }

    public long availableDonations() {
        return repository.findByStatus("Available").size();
    }

    public long acceptedDonations() {
        return repository.findByStatus("Accepted").size();
    }

    public List<FoodDonation> searchFood(String location) {
        return repository.findByLocationContainingIgnoreCase(location);
    }

    public FoodDonation getFoodById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void updateFood(FoodDonation foodDonation) {
        repository.save(foodDonation);
    }
}