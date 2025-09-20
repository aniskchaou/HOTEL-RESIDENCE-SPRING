package com.dev.delta.controllers;

import com.dev.delta.entities.Transport;
import com.dev.delta.services.TransportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/transport")
public class TransportController {
    @Autowired
    TransportService transportService;

    @GetMapping
    public String getAll(org.springframework.ui.Model model) {
        model.addAttribute("transports", transportService.findAll());
        model.addAttribute("profile", ""); // if you have a profileService
        return "transport/transports";
    }

    @GetMapping("/add")
    public String addTransportForm(org.springframework.ui.Model model) {
        model.addAttribute("transport", new Transport());
        return "transport/add-transport";
    }

    @PostMapping("/add")
    public String create(@ModelAttribute Transport entity) {
        transportService.save(entity);
        return "redirect:/transport";
    }

    @GetMapping("/edit/{id}")
    public String editTransportForm(@PathVariable Long id, org.springframework.ui.Model model) {
        model.addAttribute("transport", transportService.findById(id));
        return "transport/edit-transport";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Transport entity) {
        entity.setId(id);
        transportService.save(entity);
        return "redirect:/transport";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        transportService.delete(id);
        return "redirect:/transport";
    }
}
