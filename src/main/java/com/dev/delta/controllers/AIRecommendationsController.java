package com.dev.delta.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ai-recommendations")
public class AIRecommendationsController {
	@GetMapping
	public String listRecommendations() {
		// TODO: Add service call to fetch all recommendations
		return "ai-recommendations/list";
	}

	@GetMapping("/{id}")
	public String getRecommendation(@PathVariable Long id) {
		// TODO: Add service call to fetch recommendation by id
		return "ai-recommendations/detail";
	}

	@PostMapping
	public String createRecommendation() {
		// TODO: Add service call to create recommendation
		return "redirect:/ai-recommendations";
	}

	@PutMapping("/{id}")
	public String updateRecommendation(@PathVariable Long id) {
		// TODO: Add service call to update recommendation
		return "redirect:/ai-recommendations";
	}

	@DeleteMapping("/{id}")
	public String deleteRecommendation(@PathVariable Long id) {
		// TODO: Add service call to delete recommendation
		return "redirect:/ai-recommendations";
	}
}
