package com.dev.delta.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/helpdesk")
public class HelpdeskController {
	@GetMapping
	public String listHelpdesk() {
		// TODO: Add service call to fetch all helpdesk records
		return "helpdesk/list";
	}

	@GetMapping("/{id}")
	public String getHelpdesk(@PathVariable Long id) {
		// TODO: Add service call to fetch helpdesk record by id
		return "helpdesk/detail";
	}

	@PostMapping
	public String createHelpdesk() {
		// TODO: Add service call to create helpdesk record
		return "redirect:/helpdesk";
	}

	@PutMapping("/{id}")
	public String updateHelpdesk(@PathVariable Long id) {
		// TODO: Add service call to update helpdesk record
		return "redirect:/helpdesk";
	}

	@DeleteMapping("/{id}")
	public String deleteHelpdesk(@PathVariable Long id) {
		// TODO: Add service call to delete helpdesk record
		return "redirect:/helpdesk";
	}
}
