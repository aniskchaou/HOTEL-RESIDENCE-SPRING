package com.dev.delta.controllers;

import com.dev.delta.entities.Shop;
import com.dev.delta.services.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/shop")
public class ShopController {
    @Autowired
    ShopService shopService;

    @GetMapping
    public List<Shop> getAll() {
        return shopService.findAll();
    }

    @PostMapping
    public Shop create(@RequestBody Shop entity) {
        return shopService.save(entity);
    }

    @GetMapping("/{id}")
    public Shop getById(@PathVariable Long id) {
        return shopService.findById(id);
    }

    @PutMapping("/{id}")
    public Shop update(@PathVariable Long id, @RequestBody Shop entity) {
        entity.setId(id);
        return shopService.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        shopService.delete(id);
    }
}
