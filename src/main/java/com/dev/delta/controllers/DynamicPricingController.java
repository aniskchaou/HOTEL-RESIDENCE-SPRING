package com.dev.delta.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dynamicpricing")
public class DynamicPricingController {
	@GetMapping
	public String listPricings() {
		// TODO: Add service call to fetch all pricing records
		return "dynamicpricing/list";
	}

	@GetMapping("/{id}")
	public String getPricing(@PathVariable Long id) {
		// TODO: Add service call to fetch pricing record by id
		return "dynamicpricing/detail";
	}

	@PostMapping
	public String createPricing() {
		// TODO: Add service call to create pricing record
		return "redirect:/dynamicpricing";
	}

	@PutMapping("/{id}")
	public String updatePricing(@PathVariable Long id) {
		// TODO: Add service call to update pricing record
		return "redirect:/dynamicpricing";
	}

	@DeleteMapping("/{id}")
	public String deletePricing(@PathVariable Long id) {
		// TODO: Add service call to delete pricing record
		return "redirect:/dynamicpricing";
	}
}
