package com.dev.delta.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/procurement")
public class ProcurementController {
	@GetMapping
	public String listProcurements() {
		// TODO: Add service call to fetch all procurements
		return "procurement/list";
	}

	@GetMapping("/{id}")
	public String getProcurement(@PathVariable Long id) {
		// TODO: Add service call to fetch procurement by id
		return "procurement/detail";
	}

	@PostMapping
	public String createProcurement() {
		// TODO: Add service call to create procurement
		return "redirect:/procurement";
	}

	@PutMapping("/{id}")
	public String updateProcurement(@PathVariable Long id) {
		// TODO: Add service call to update procurement
		return "redirect:/procurement";
	}

	@DeleteMapping("/{id}")
	public String deleteProcurement(@PathVariable Long id) {
		// TODO: Add service call to delete procurement
		return "redirect:/procurement";
	}
}
