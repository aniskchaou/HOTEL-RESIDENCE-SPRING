package com.dev.delta.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.dev.delta.entities.Shop;
import com.dev.delta.repositories.ShopRepository;

@Component
public class ShopDTO implements DTO {
    @Autowired
    ShopRepository shopRepository;

    @Override
    public void populate() {
        Shop shop = new Shop();
        shop.setName("Gift Shop");
        shop.setStatus("Open");
        //shop.setManager("Sarah");
        shopRepository.save(shop);
    }
}
