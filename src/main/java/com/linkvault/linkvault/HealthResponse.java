package com.linkvault.linkvault;

class HealthResponse {
	private final String status;

	HealthResponse(String status) {
		this.status = status;
	}

	public String getStatus() {
		return status;
	}
}
