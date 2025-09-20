package com.dev.delta.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.dev.delta.entities.EventCalendar;
import com.dev.delta.repositories.EventCalendarRepository;

@Component
public class EventCalendarDTO implements DTO {
    @Autowired
    EventCalendarRepository eventCalendarRepository;

    @Override
    public void populate() {
        EventCalendar event = new EventCalendar();
//        event.setTitle("Annual Meeting");
//        event.setDate("2025-09-01");
//        event.setLocation("Conference Room");
        eventCalendarRepository.save(event);
    }
}
