package com.dev.delta.services;

import com.dev.delta.entities.EventCalendar;
import com.dev.delta.repositories.EventCalendarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventCalendarService {
    @Autowired
    EventCalendarRepository eventCalendarRepository;

    public List<EventCalendar> findAll() {
        return eventCalendarRepository.findAll();
    }

    public EventCalendar save(EventCalendar entity) {
        return eventCalendarRepository.save(entity);
    }

    public void delete(Long id) {
        eventCalendarRepository.deleteById(id);
    }

    public EventCalendar findById(Long id) {
        return eventCalendarRepository.findById(id).orElse(null);
    }
}
