package com.dev.delta.controllers;

import com.dev.delta.entities.LateCheckout;
import com.dev.delta.services.LateCheckoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/latecheckout")
public class LateCheckoutController {
    @Autowired
    LateCheckoutService lateCheckoutService;

    @GetMapping
    public List<LateCheckout> getAll() {
        return lateCheckoutService.findAll();
    }

    @PostMapping
    public LateCheckout create(@RequestBody LateCheckout entity) {
        return lateCheckoutService.save(entity);
    }

    @GetMapping("/{id}")
    public LateCheckout getById(@PathVariable Long id) {
        return lateCheckoutService.findById(id);
    }

    @PutMapping("/{id}")
    public LateCheckout update(@PathVariable Long id, @RequestBody LateCheckout entity) {
        entity.setId(id);
        return lateCheckoutService.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        lateCheckoutService.delete(id);
    }
}
