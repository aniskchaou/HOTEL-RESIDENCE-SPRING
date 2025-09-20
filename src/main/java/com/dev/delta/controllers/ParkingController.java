package com.dev.delta.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/parking")
public class ParkingController {
	@Autowired
	private com.dev.delta.services.ParkingService parkingService;

	@GetMapping
	public java.util.List<com.dev.delta.entities.Parking> listParking() {
		return parkingService.findAll();
	}

	@GetMapping("/{id}")
	public com.dev.delta.entities.Parking getParking(@PathVariable Long id) {
		return parkingService.findById(id);
	}

	@PostMapping
	public com.dev.delta.entities.Parking createParking(@RequestBody com.dev.delta.entities.Parking parking) {
		return parkingService.save(parking);
	}

	@PutMapping("/{id}")
	public com.dev.delta.entities.Parking updateParking(@PathVariable Long id, @RequestBody com.dev.delta.entities.Parking parking) {
		return parkingService.update(id, parking);
	}

	@DeleteMapping("/{id}")
	public void deleteParking(@PathVariable Long id) {
		parkingService.delete(id);
	}
}

