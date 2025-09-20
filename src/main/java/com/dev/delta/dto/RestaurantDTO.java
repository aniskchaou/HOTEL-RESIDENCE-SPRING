package com.dev.delta.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.dev.delta.entities.Restaurant;
import com.dev.delta.repositories.RestaurantRepository;

@Component
public class RestaurantDTO implements DTO {
    @Autowired
    RestaurantRepository restaurantRepository;

    @Override
    public void populate() {
        Restaurant restaurant = new Restaurant();
        restaurant.setName("Main Restaurant");
        restaurant.setStatus("Open");
        //restaurant.setManager("Chef Pierre");
        restaurantRepository.save(restaurant);
    }
}
