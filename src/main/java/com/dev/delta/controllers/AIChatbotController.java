package com.dev.delta.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ai-chatbot")
public class AIChatbotController {
	@GetMapping
	public String listChatbots() {
		// TODO: Add service call to fetch all chatbots
		return "ai-chatbot/list";
	}

	@GetMapping("/{id}")
	public String getChatbot(@PathVariable Long id) {
		// TODO: Add service call to fetch chatbot by id
		return "ai-chatbot/detail";
	}

	@PostMapping
	public String createChatbot() {
		// TODO: Add service call to create chatbot
		return "redirect:/ai-chatbot";
	}

	@PutMapping("/{id}")
	public String updateChatbot(@PathVariable Long id) {
		// TODO: Add service call to update chatbot
		return "redirect:/ai-chatbot";
	}

	@DeleteMapping("/{id}")
	public String deleteChatbot(@PathVariable Long id) {
		// TODO: Add service call to delete chatbot
		return "redirect:/ai-chatbot";
	}
}
