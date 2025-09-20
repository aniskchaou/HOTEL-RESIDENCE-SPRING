package com.dev.delta.controllers;

import com.dev.delta.entities.RoomCleaning;
import com.dev.delta.services.RoomCleaningService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/roomcleaning")
public class RoomCleaningController {
    @Autowired
    RoomCleaningService roomCleaningService;

    @GetMapping
    public String getAll(Model model) {

        List<RoomCleaning> roomCleanings = roomCleaningService.findAll();
        if (roomCleanings.isEmpty()) {
            roomCleanings = new ArrayList<>();
            roomCleanings.add(new RoomCleaning());
            roomCleanings.add(new RoomCleaning());
            roomCleanings.add(new RoomCleaning());
        }
        model.addAttribute("roomCleanings", roomCleanings);
        Map<String, String> header = new HashMap<>();
        header.put("messageone", "Welcome!");
        model.addAttribute("header", header);
        return "roomcleaning/list";
    }

    @PostMapping
    public String create(RoomCleaning entity) {
        roomCleaningService.save(entity);
        return "redirect:/roomcleaning";
    }

    @GetMapping("/{id}")
    public String getById(@PathVariable Long id) {
        // model.addAttribute("roomCleaning", roomCleaningService.findById(id));
        return "roomcleaning/detail";
    }

    @PutMapping("/{id}")
    public String update(@PathVariable Long id, RoomCleaning entity) {
        entity.setId(id);
        roomCleaningService.save(entity);
        return "redirect:/roomcleaning";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        roomCleaningService.delete(id);
        return "redirect:/roomcleaning";
    }
}
