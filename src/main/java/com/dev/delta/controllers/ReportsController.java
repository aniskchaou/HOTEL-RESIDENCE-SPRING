package com.dev.delta.controllers;

import com.dev.delta.entities.Reports;
import com.dev.delta.services.ReportsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/reports")
public class ReportsController {
    @Autowired
    ReportsService reportsService;

    @GetMapping
    public List<Reports> getAll() {
        return reportsService.findAll();
    }

    @PostMapping
    public Reports create(@RequestBody Reports entity) {
        return reportsService.save(entity);
    }

    @GetMapping("/{id}")
    public Reports getById(@PathVariable Long id) {
        return reportsService.findById(id);
    }

    @PutMapping("/{id}")
    public Reports update(@PathVariable Long id, @RequestBody Reports entity) {
        entity.setId(id);
        return reportsService.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        reportsService.delete(id);
    }
}
