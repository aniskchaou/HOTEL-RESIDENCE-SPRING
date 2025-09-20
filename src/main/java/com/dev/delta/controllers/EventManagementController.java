package com.dev.delta.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/eventmanagement")
public class EventManagementController {
	@GetMapping
	public String listEvents() {
		// TODO: Add service call to fetch all events
		return "eventmanagement/list";
	}

	@GetMapping("/{id}")
	public String getEvent(@PathVariable Long id) {
		// TODO: Add service call to fetch event by id
		return "eventmanagement/detail";
	}

	@PostMapping
	public String createEvent() {
		// TODO: Add service call to create event
		return "redirect:/eventmanagement";
	}

	@PutMapping("/{id}")
	public String updateEvent(@PathVariable Long id) {
		// TODO: Add service call to update event
		return "redirect:/eventmanagement";
	}

	@DeleteMapping("/{id}")
	public String deleteEvent(@PathVariable Long id) {
		// TODO: Add service call to delete event
		return "redirect:/eventmanagement";
	}
}
