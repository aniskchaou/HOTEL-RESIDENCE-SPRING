package com.dev.delta.controllers;

import com.dev.delta.entities.Bar;
import com.dev.delta.services.BarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/bar")
public class BarController {
    @Autowired
    BarService barService;

    @GetMapping
    public List<Bar> getAll() {
        return barService.findAll();
    }

    @PostMapping
    public Bar create(@RequestBody Bar entity) {
        return barService.save(entity);
    }

    @GetMapping("/{id}")
    public Bar getById(@PathVariable Long id) {
        return barService.findById(id);
    }

    @PutMapping("/{id}")
    public Bar update(@PathVariable Long id, @RequestBody Bar entity) {
        entity.setId(id);
        return barService.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        barService.delete(id);
    }
}
