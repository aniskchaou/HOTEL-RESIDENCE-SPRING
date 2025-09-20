package com.dev.delta.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/paymentgateway")
public class PaymentGatewayController {
	@GetMapping
	public String listGateways() {
		// TODO: Add service call to fetch all payment gateways
		return "paymentgateway/list";
	}

	@GetMapping("/{id}")
	public String getGateway(@PathVariable Long id) {
		// TODO: Add service call to fetch payment gateway by id
		return "paymentgateway/detail";
	}

	@PostMapping
	public String createGateway() {
		// TODO: Add service call to create payment gateway
		return "redirect:/paymentgateway";
	}

	@PutMapping("/{id}")
	public String updateGateway(@PathVariable Long id) {
		// TODO: Add service call to update payment gateway
		return "redirect:/paymentgateway";
	}

	@DeleteMapping("/{id}")
	public String deleteGateway(@PathVariable Long id) {
		// TODO: Add service call to delete payment gateway
		return "redirect:/paymentgateway";
	}
}
