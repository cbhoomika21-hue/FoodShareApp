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

    public FoodDonation saveFood(FoodDonation foodDonation){
        return repository.save(foodDonation);
    }

    public List<FoodDonation> getAvailableFood(){
        return repository.findByStatus("Available");
    }

    public void acceptFood(Long id){
        FoodDonation food = repository.findById(id).orElse(null);

        if(food!=null){
            food.setStatus("Accepted");
            repository.save(food);
        }
    }

    public List<FoodDonation> getAllFood(){
        return repository.findAll();
    }

    public void deleteFood(Long id){
        repository.deleteById(id);
    }

    public long totalDonations(){
        return repository.count();
    }

    public long availableDonations(){
        return repository.findByStatus("Available").size();
    }

    public long acceptedDonations(){
        return repository.findByStatus("Accepted").size();
    }

    public List<FoodDonation> searchFood(String location){
        return repository.findByLocationContainingIgnoreCase(location);
    }
}