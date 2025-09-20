package com.dev.delta.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/channelmanager")
public class ChannelManagerController {
	@GetMapping
	public String listChannels() {
		// TODO: Add service call to fetch all channels
		return "channelmanager/list";
	}

	@GetMapping("/{id}")
	public String getChannel(@PathVariable Long id) {
		// TODO: Add service call to fetch channel by id
		return "channelmanager/detail";
	}

	@PostMapping
	public String createChannel() {
		// TODO: Add service call to create channel
		return "redirect:/channelmanager";
	}

	@PutMapping("/{id}")
	public String updateChannel(@PathVariable Long id) {
		// TODO: Add service call to update channel
		return "redirect:/channelmanager";
	}

	@DeleteMapping("/{id}")
	public String deleteChannel(@PathVariable Long id) {
		// TODO: Add service call to delete channel
		return "redirect:/channelmanager";
	}
}
