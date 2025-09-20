package com.dev.delta.controllers;

import com.dev.delta.entities.Support;
import com.dev.delta.services.SupportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/support")
public class SupportController {
    @Autowired
    SupportService supportService;

    @GetMapping
    public List<Support> getAll() {
        return supportService.findAll();
    }

    @PostMapping
    public Support create(@RequestBody Support entity) {
        return supportService.save(entity);
    }

    @GetMapping("/{id}")
    public Support getById(@PathVariable Long id) {
        return supportService.findById(id);
    }

    @PutMapping("/{id}")
    public Support update(@PathVariable Long id, @RequestBody Support entity) {
        entity.setId(id);
        return supportService.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        supportService.delete(id);
    }
}
