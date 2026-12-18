package com.linkvault.linkvault;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "links")
class Link {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(
		name = "code",
		length = 20,
		nullable = false,
		unique = true
	)
	private String code;

	@Column(name = "original_url", nullable = false)
	private String originalUrl;

	@Column(name = "expires_at")
	private LocalDateTime expiresAt;

	// The database manages this timestamp when a link is created.
	@Column(
		name = "created_at",
		nullable = false,
		insertable = false,
		updatable = false
	)

	private LocalDateTime createdAt;

	// Each link belongs to one user;
	// the foreign key is stored in links.user_id
	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	Link() {
	}

	Link(String code,
		 String originalUrl,
		 LocalDateTime expiresAt,
		 User user) {
		this.code = code;
		this.originalUrl = originalUrl;
		this.expiresAt = expiresAt;
		this.user = user;
	}

	Long getId() {
		return id;
	}

	String getCode() {
		return code;
	}

	User getUser() {
		return user;
	}
}
