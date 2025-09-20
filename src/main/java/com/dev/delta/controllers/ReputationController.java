package com.dev.delta.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reputation")
public class ReputationController {
	@GetMapping
	public String listReputations() {
		// TODO: Add service call to fetch all reputations
		return "reputation/list";
	}

	@GetMapping("/{id}")
	public String getReputation(@PathVariable Long id) {
		// TODO: Add service call to fetch reputation by id
		return "reputation/detail";
	}

	@PostMapping
	public String createReputation() {
		// TODO: Add service call to create reputation
		return "redirect:/reputation";
	}

	@PutMapping("/{id}")
	public String updateReputation(@PathVariable Long id) {
		// TODO: Add service call to update reputation
		return "redirect:/reputation";
	}

	@DeleteMapping("/{id}")
	public String deleteReputation(@PathVariable Long id) {
		// TODO: Add service call to delete reputation
		return "redirect:/reputation";
	}
}
