package com.dev.delta.controllers;

import com.dev.delta.entities.EventCalendar;
import com.dev.delta.services.EventCalendarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/eventcalendar")
public class EventCalendarController {
    @Autowired
    EventCalendarService eventCalendarService;

    @GetMapping
    public List<EventCalendar> getAll() {
        return eventCalendarService.findAll();
    }

    @PostMapping
    public EventCalendar create(@RequestBody EventCalendar entity) {
        return eventCalendarService.save(entity);
    }

    @GetMapping("/{id}")
    public EventCalendar getById(@PathVariable Long id) {
        return eventCalendarService.findById(id);
    }

    @PutMapping("/{id}")
    public EventCalendar update(@PathVariable Long id, @RequestBody EventCalendar entity) {
        entity.setId(id);
        return eventCalendarService.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        eventCalendarService.delete(id);
    }
}
