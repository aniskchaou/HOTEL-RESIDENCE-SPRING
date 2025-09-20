package com.dev.delta.controllers;

import com.dev.delta.entities.Feedback;
import com.dev.delta.services.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/feedback")
public class FeedbackController {
    @Autowired
    FeedbackService feedbackService;

    @GetMapping
    public List<Feedback> getAll() {
        return feedbackService.findAll();
    }

    @PostMapping
    public Feedback create(@RequestBody Feedback entity) {
        return feedbackService.save(entity);
    }

    @GetMapping("/{id}")
    public Feedback getById(@PathVariable Long id) {
        return feedbackService.findById(id);
    }

    @PutMapping("/{id}")
    public Feedback update(@PathVariable Long id, @RequestBody Feedback entity) {
        entity.setId(id);
        return feedbackService.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        feedbackService.delete(id);
    }
}
