package com.linkvault.linkvault;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "users")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(
		name = "username",
		length = 50,
		nullable = false
	)
	private String username;

	@Column(
		name = "email",
		length = 255,
		nullable = false,
		unique = true
	)
	private String email;

	@Column(
		name = "password_hash",
		length = 255,
		nullable = false
	)
	private String passwordHash;

	// The database manages this timestamp when a user is created.
	@Column(
		name = "created_at",
		nullable = false,
		insertable = false,
		updatable = false
	)

	private LocalDateTime createdAt;

	// A user can own multiple shortened links.
	@OneToMany(mappedBy = "user")
	private List<Link> links;

	public User() {
	}

	public User(String username, String email, String passwordHash) {
		this.username = username;
		this.email = email;
		this.passwordHash = passwordHash;
	}

	public Long getId() {
		return id;
	}

	public String getUsername() {
		return username;
	}

	public String getEmail() {
		return email;
	}
}
