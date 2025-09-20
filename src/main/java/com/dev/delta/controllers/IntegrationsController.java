package com.dev.delta.controllers;

import com.dev.delta.entities.Integrations;
import com.dev.delta.services.IntegrationsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/integrations")
public class IntegrationsController {
    @Autowired
    IntegrationsService integrationsService;

    @GetMapping
    public List<Integrations> getAll() {
        return integrationsService.findAll();
    }

    @PostMapping
    public Integrations create(@RequestBody Integrations entity) {
        return integrationsService.save(entity);
    }

    @GetMapping("/{id}")
    public Integrations getById(@PathVariable Long id) {
        return integrationsService.findById(id);
    }

    @PutMapping("/{id}")
    public Integrations update(@PathVariable Long id, @RequestBody Integrations entity) {
        entity.setId(id);
        return integrationsService.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        integrationsService.delete(id);
    }
}
