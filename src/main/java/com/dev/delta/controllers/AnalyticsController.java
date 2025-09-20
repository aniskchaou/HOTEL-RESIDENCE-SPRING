package com.dev.delta.controllers;

import com.dev.delta.entities.Analytics;
import com.dev.delta.services.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/analytics")
public class AnalyticsController {
    @Autowired
    AnalyticsService analyticsService;

    @GetMapping
    public List<Analytics> getAll() {
        return analyticsService.findAll();
    }

    @PostMapping
    public Analytics create(@RequestBody Analytics entity) {
        return analyticsService.save(entity);
    }

    @GetMapping("/{id}")
    public Analytics getById(@PathVariable Long id) {
        return analyticsService.findById(id);
    }

    @PutMapping("/{id}")
    public Analytics update(@PathVariable Long id, @RequestBody Analytics entity) {
        entity.setId(id);
        return analyticsService.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        analyticsService.delete(id);
    }
}
