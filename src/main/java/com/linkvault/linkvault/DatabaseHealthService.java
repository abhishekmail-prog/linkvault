package com.linkvault.linkvault;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
class DatabaseHealthService {
	private final JdbcTemplate jdbcTemplate;

	DatabaseHealthService(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public boolean isDatabaseAvailable() {
		int result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
		return result == 1;
	}
}
