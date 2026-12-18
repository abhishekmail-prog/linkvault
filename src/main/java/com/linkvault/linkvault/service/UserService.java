package com.linkvault.linkvault.service;

import com.linkvault.linkvault.User;
import com.linkvault.linkvault.UserRepository;
import com.linkvault.linkvault.dto.RegisterRequest;
import com.linkvault.linkvault.exception.EmailAlreadyExistsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	public User register(RegisterRequest request) {

		// Prevent registration when an account already uses this email.
		if (userRepository.existsByEmail(request.getEmail())) {
			throw new EmailAlreadyExistsException(request.getEmail());
		}

		// Store only the BCrypt hash, not the original password.
		String passwordHash = passwordEncoder.encode(request.getPassword());

		User user = new User(
			request.getUsername(),
			request.getEmail(),
			passwordHash
		);

		return userRepository.save(user);
	}
}