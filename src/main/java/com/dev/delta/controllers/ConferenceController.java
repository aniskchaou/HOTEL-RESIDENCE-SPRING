package com.dev.delta.controllers;

import com.dev.delta.entities.Conference;
import com.dev.delta.services.ConferenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/conference")
public class ConferenceController {
    @Autowired
    ConferenceService conferenceService;

    @GetMapping
    public List<Conference> getAll() {
        return conferenceService.findAll();
    }

    @PostMapping
    public Conference create(@RequestBody Conference entity) {
        return conferenceService.save(entity);
    }

    @GetMapping("/{id}")
    public Conference getById(@PathVariable Long id) {
        return conferenceService.findById(id);
    }

    @PutMapping("/{id}")
    public Conference update(@PathVariable Long id, @RequestBody Conference entity) {
        entity.setId(id);
        return conferenceService.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        conferenceService.delete(id);
    }
}
