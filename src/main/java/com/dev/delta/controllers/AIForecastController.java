package com.dev.delta.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ai-forecast")
public class AIForecastController {
	@GetMapping
	public String listForecasts() {
		// TODO: Add service call to fetch all forecasts
		return "ai-forecast/list";
	}

	@GetMapping("/{id}")
	public String getForecast(@PathVariable Long id) {
		// TODO: Add service call to fetch forecast by id
		return "ai-forecast/detail";
	}

	@PostMapping
	public String createForecast() {
		// TODO: Add service call to create forecast
		return "redirect:/ai-forecast";
	}

	@PutMapping("/{id}")
	public String updateForecast(@PathVariable Long id) {
		// TODO: Add service call to update forecast
		return "redirect:/ai-forecast";
	}

	@DeleteMapping("/{id}")
	public String deleteForecast(@PathVariable Long id) {
		// TODO: Add service call to delete forecast
		return "redirect:/ai-forecast";
	}
}
