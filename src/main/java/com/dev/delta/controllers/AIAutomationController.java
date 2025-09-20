package com.dev.delta.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ai-automation")
public class AIAutomationController {
	@GetMapping
	public String listAutomations() {
		// TODO: Add service call to fetch all automations
		return "ai-automation/list";
	}

	@GetMapping("/{id}")
	public String getAutomation(@PathVariable Long id) {
		// TODO: Add service call to fetch automation by id
		return "ai-automation/detail";
	}

	@PostMapping
	public String createAutomation() {
		// TODO: Add service call to create automation
		return "redirect:/ai-automation";
	}

	@PutMapping("/{id}")
	public String updateAutomation(@PathVariable Long id) {
		// TODO: Add service call to update automation
		return "redirect:/ai-automation";
	}

	@DeleteMapping("/{id}")
	public String deleteAutomation(@PathVariable Long id) {
		// TODO: Add service call to delete automation
		return "redirect:/ai-automation";
	}
}
