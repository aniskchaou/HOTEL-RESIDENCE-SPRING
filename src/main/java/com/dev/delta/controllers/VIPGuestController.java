package com.dev.delta.controllers;

import com.dev.delta.entities.VIPGuest;
import com.dev.delta.services.VIPGuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/vipguests")
public class VIPGuestController {
    @Autowired
    VIPGuestService vipGuestService;

    @GetMapping
    public List<VIPGuest> getAll() {
        return vipGuestService.findAll();
    }

    @PostMapping
    public VIPGuest create(@RequestBody VIPGuest entity) {
        return vipGuestService.save(entity);
    }

    @GetMapping("/{id}")
    public VIPGuest getById(@PathVariable Long id) {
        return vipGuestService.findById(id);
    }

    @PutMapping("/{id}")
    public VIPGuest update(@PathVariable Long id, @RequestBody VIPGuest entity) {
        entity.setId(id);
        return vipGuestService.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        vipGuestService.delete(id);
    }
}
