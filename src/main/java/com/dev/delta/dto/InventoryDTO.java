package com.dev.delta.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.dev.delta.entities.Inventory;
import com.dev.delta.repositories.InventoryRepository;

@Component
public class InventoryDTO implements DTO {
    @Autowired
    InventoryRepository inventoryRepository;

    @Override
    public void populate() {
        Inventory towel = new Inventory();
        towel.setItemName("Towel");
        towel.setQuantity(100);
        towel.setLocation("Housekeeping");
        towel.setStatus("In Stock");
        inventoryRepository.save(towel);

        Inventory shampoo = new Inventory();
        shampoo.setItemName("Shampoo");
        shampoo.setQuantity(50);
        shampoo.setLocation("Store");
        shampoo.setStatus("Low Stock");
        inventoryRepository.save(shampoo);

        Inventory bedsheet = new Inventory();
        bedsheet.setItemName("Bedsheet");
        bedsheet.setQuantity(200);
        bedsheet.setLocation("Laundry");
        bedsheet.setStatus("In Stock");
        inventoryRepository.save(bedsheet);
    }
}
