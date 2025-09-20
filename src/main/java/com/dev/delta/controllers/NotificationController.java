package com.dev.delta.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/notifications")
public class NotificationController {
	@Autowired
	private com.dev.delta.services.NotificationService notificationService;

	@GetMapping
	public java.util.List<com.dev.delta.entities.Notification> listNotifications() {
		return notificationService.findAll();
	}

	@GetMapping("/{id}")
	public com.dev.delta.entities.Notification getNotification(@PathVariable Long id) {
		return notificationService.findById(id);
	}

	@PostMapping
	public com.dev.delta.entities.Notification createNotification(@RequestBody com.dev.delta.entities.Notification notification) {
		return notificationService.save(notification);
	}

	@PutMapping("/{id}")
	public com.dev.delta.entities.Notification updateNotification(@PathVariable Long id, @RequestBody com.dev.delta.entities.Notification notification) {
		return notificationService.update(id, notification);
	}

	@DeleteMapping("/{id}")
	public void deleteNotification(@PathVariable Long id) {
		notificationService.delete(id);
	}
}
