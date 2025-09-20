package com.dev.delta.controllers;

import com.dev.delta.entities.AuditLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/auditlog")
public class AuditLogController {
	@Autowired
	private com.dev.delta.services.AuditLogService auditLogService;

	@GetMapping
	public List<AuditLog> listAuditLogs() {
		return null;
	}

	@GetMapping("/{id}")
	public com.dev.delta.entities.AuditLog getAuditLog(@PathVariable Long id) {
		return auditLogService.findById(id);
	}

	@PostMapping
	public com.dev.delta.entities.AuditLog createAuditLog(@RequestBody com.dev.delta.entities.AuditLog auditLog) {
		return auditLogService.save(auditLog);
	}

	@PutMapping("/{id}")
	public com.dev.delta.entities.AuditLog updateAuditLog(@PathVariable Long id, @RequestBody com.dev.delta.entities.AuditLog auditLog) {
		return auditLogService.update(id, auditLog);
	}

	@DeleteMapping("/{id}")
	public void deleteAuditLog(@PathVariable Long id) {
		auditLogService.delete(id);
	}
}
