package com.linkvault.linkvault;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class HealthController {
	private final DatabaseHealthService databaseHealth;

	@GetMapping("/health")
	HealthResponse health() {
		return new HealthResponse("UP");
	}

	HealthController(DatabaseHealthService databaseHealth) {
		this.databaseHealth = databaseHealth;
	}

	// Checks database connectivity by executing a simple SQL query.
	@GetMapping("/health/database")
	HealthResponse databaseCheck() {
		return (databaseHealth.isDatabaseAvailable()) ?
			new HealthResponse("UP") : new HealthResponse("DOWN");
	}
}
