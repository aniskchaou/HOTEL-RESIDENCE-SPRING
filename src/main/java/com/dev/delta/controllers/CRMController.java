package com.dev.delta.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/crm")
public class CRMController {
	@GetMapping
	public String listCrms() {
		// TODO: Add service call to fetch all CRM records
		return "crm/list";
	}

	@GetMapping("/{id}")
	public String getCrm(@PathVariable Long id) {
		// TODO: Add service call to fetch CRM record by id
		return "crm/detail";
	}

	@PostMapping
	public String createCrm() {
		// TODO: Add service call to create CRM record
		return "redirect:/crm";
	}

	@PutMapping("/{id}")
	public String updateCrm(@PathVariable Long id) {
		// TODO: Add service call to update CRM record
		return "redirect:/crm";
	}

	@DeleteMapping("/{id}")
	public String deleteCrm(@PathVariable Long id) {
		// TODO: Add service call to delete CRM record
		return "redirect:/crm";
	}
}
