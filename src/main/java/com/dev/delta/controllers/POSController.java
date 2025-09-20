package com.dev.delta.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pos")
public class POSController {
	@GetMapping
	public String listPOS() {
		// TODO: Add service call to fetch all POS records
		return "pos/list";
	}

	@GetMapping("/{id}")
	public String getPOS(@PathVariable Long id) {
		// TODO: Add service call to fetch POS record by id
		return "pos/detail";
	}

	@PostMapping
	public String createPOS() {
		// TODO: Add service call to create POS record
		return "redirect:/pos";
	}

	@PutMapping("/{id}")
	public String updatePOS(@PathVariable Long id) {
		// TODO: Add service call to update POS record
		return "redirect:/pos";
	}

	@DeleteMapping("/{id}")
	public String deletePOS(@PathVariable Long id) {
		// TODO: Add service call to delete POS record
		return "redirect:/pos";
	}
}
