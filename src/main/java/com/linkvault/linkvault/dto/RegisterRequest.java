package com.linkvault.linkvault.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequest {
	@NotBlank
	@Size(max = 50)
	private String username;

	@NotBlank
	@Email
	@Size(max = 255)
	private String email;

	@NotBlank
	@Size(min = 8, max = 72)
	private String password;

	public String getUsername() {
		return username;
	}

	public String getEmail() {
		return email;
	}

	public String getPassword() {
		return password;
	}

	@AssertTrue(message = "Password must not exceed 72 UTF-8 bytes")

	// BCrypt processes at most 72 password bytes, so validate the UTF-8 length.
	public boolean isPasswordWithinBcryptLimit() {
		return password == null ||
			password.getBytes(java.nio.charset.StandardCharsets.UTF_8).length <= 72;
	}
}