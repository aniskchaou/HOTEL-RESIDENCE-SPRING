package com.dev.delta.controllers;

import com.dev.delta.entities.GuestHistory;
import com.dev.delta.services.GuestHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/guesthistory")
public class GuestHistoryController {
    @Autowired
    GuestHistoryService guestHistoryService;

    @GetMapping
    public List<GuestHistory> getAll() {
        return guestHistoryService.findAll();
    }

    @PostMapping
    public GuestHistory create(@RequestBody GuestHistory entity) {
        return guestHistoryService.save(entity);
    }

    @GetMapping("/{id}")
    public GuestHistory getById(@PathVariable Long id) {
        return guestHistoryService.findById(id);
    }

    @PutMapping("/{id}")
    public GuestHistory update(@PathVariable Long id, @RequestBody GuestHistory entity) {
        entity.setId(id);
        return guestHistoryService.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        guestHistoryService.delete(id);
    }
}
