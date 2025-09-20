package com.dev.delta.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/inventory")
public class InventoryController {
	@Autowired
	private com.dev.delta.services.InventoryService inventoryService;

	@GetMapping
	public String listInventory(Model model) {
		// TODO: Add service call to fetch all inventory items
		model.addAttribute("inventoryItems", inventoryService.findAll());
		return "inventory/list";
	}

	@GetMapping("/{id}")
	public String getInventory(@PathVariable Long id) {
		// TODO: Add service call to fetch inventory item by id
		// Example: model.addAttribute("item", inventoryService.findById(id));
		return "inventory/detail";
	}

	@PostMapping
	public String createInventory() {
		// TODO: Add service call to create inventory item
		// Example: inventoryService.save(inventory);
		return "redirect:/inventory";
	}

	@PutMapping("/{id}")
	public String updateInventory(@PathVariable Long id) {
		// TODO: Add service call to update inventory item
		// Example: inventoryService.update(id, inventory);
		return "redirect:/inventory";
	}

	@DeleteMapping("/{id}")
	public String deleteInventory(@PathVariable Long id) {
		// TODO: Add service call to delete inventory item
		// Example: inventoryService.delete(id);
		return "redirect:/inventory";
	}
}

