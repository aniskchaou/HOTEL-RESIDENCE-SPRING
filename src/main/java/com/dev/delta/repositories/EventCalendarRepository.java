package com.dev.delta.repositories;

import com.dev.delta.entities.EventCalendar;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventCalendarRepository extends JpaRepository<EventCalendar, Long> {
}
