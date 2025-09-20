package com.dev.delta.services;

import com.dev.delta.entities.Restaurant;
import com.dev.delta.repositories.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {
    @Autowired
    RestaurantRepository restaurantRepository;

    public List<Restaurant> findAll() {
        return restaurantRepository.findAll();
    }

    public Restaurant save(Restaurant entity) {
        return restaurantRepository.save(entity);
    }

    public void delete(Long id) {
        restaurantRepository.deleteById(id);
    }

    public Restaurant findById(Long id) {
        return restaurantRepository.findById(id).orElse(null);
    }
}
