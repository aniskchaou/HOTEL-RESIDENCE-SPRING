package com.dev.delta.services;

import com.dev.delta.entities.Shop;
import com.dev.delta.repositories.ShopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShopService {
    @Autowired
    ShopRepository shopRepository;

    public List<Shop> findAll() {
        return shopRepository.findAll();
    }

    public Shop save(Shop entity) {
        return shopRepository.save(entity);
    }

    public void delete(Long id) {
        shopRepository.deleteById(id);
    }

    public Shop findById(Long id) {
        return shopRepository.findById(id).orElse(null);
    }
}
