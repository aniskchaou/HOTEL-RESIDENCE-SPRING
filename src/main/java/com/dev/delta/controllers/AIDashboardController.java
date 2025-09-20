
package com.dev.delta.controllers;

import com.dev.delta.dto.AIDashboardDTO;
import com.dev.delta.service.AIDashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ai-dashboard")
public class AIDashboardController {
	@Autowired
	private AIDashboardService dashboardService;

	@GetMapping
	public String listDashboards(Model model) {
		model.addAttribute("aiDashboards", dashboardService.findAll());
		return "ai-dashboard/list";
	}

	@GetMapping("/{id}")
	public String getDashboard(@PathVariable Long id, Model model) {
		model.addAttribute("dashboard", dashboardService.findById(id));
		return "ai-dashboard/detail";
	}

	@PostMapping
	public String createDashboard(@ModelAttribute AIDashboardDTO dashboard) {
		dashboardService.save(dashboard);
		return "redirect:/ai-dashboard";
	}

	@PostMapping("/update/{id}")
	public String updateDashboard(@PathVariable Long id, @ModelAttribute AIDashboardDTO dashboard) {
		dashboardService.update(id, dashboard);
		return "redirect:/ai-dashboard";
	}

	@GetMapping("/delete/{id}")
	public String deleteDashboard(@PathVariable Long id) {
		dashboardService.delete(id);
		return "redirect:/ai-dashboard";
	}

	@GetMapping("/add-ai-dashboard")
	public String showCreateForm(Model model) {
		model.addAttribute("dashboard", new com.dev.delta.dto.AIDashboardDTO());
		return "ai-dashboard/form";
	}

	@GetMapping("/edit-ai-dashboard/{id}")
	public String showEditForm(@PathVariable Long id, Model model) {
		model.addAttribute("dashboard", dashboardService.findById(id));
		return "ai-dashboard/form";
	}
}
