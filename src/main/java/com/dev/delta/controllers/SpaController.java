package com.dev.delta.controllers;

import com.dev.delta.entities.Spa;
import com.dev.delta.services.SpaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/spa")
public class SpaController {
    @Autowired
    SpaService spaService;

    @GetMapping
    public List<Spa> getAll() {
        return spaService.findAll();
    }

    @PostMapping
    public Spa create(@RequestBody Spa entity) {
        return spaService.save(entity);
    }

    @GetMapping("/{id}")
    public Spa getById(@PathVariable Long id) {
        return spaService.findById(id);
    }

    @PutMapping("/{id}")
    public Spa update(@PathVariable Long id, @RequestBody Spa entity) {
        entity.setId(id);
        return spaService.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        spaService.delete(id);
    }
}
