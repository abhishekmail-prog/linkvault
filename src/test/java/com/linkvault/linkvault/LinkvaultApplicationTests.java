package com.linkvault.linkvault;

import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class LinkvaultApplicationTests {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private LinkRepository linkRepository;

	@Test
	void contextLoads() {
	}

	// Verifies that  a user can be persisted and retreived from the database.
	@Test
	@Transactional
	void shouldSaveAndRetrieveUser() {
		String testEmail = "testuser-" + UUID.randomUUID() + "@linkvault.com";

		User user = new User(
			"testuser",
			testEmail,
			"test_hash"
		);

		User savedUser = userRepository.save(user);

		assertNotNull(savedUser.getId());
		assertEquals("testuser", savedUser.getUsername());

		User retrievedUser = userRepository.findById(savedUser.getId())
		    .orElseThrow();

		assertEquals("testuser", retrievedUser.getUsername());
	}

	// Verifies link persistence and its association with the owning user.
	@Test
	@Transactional
	void shouldSaveAndRetrieveLink() {
		String testEmail = "linkvault-" + UUID.randomUUID() + "@linkvault.com";

		User user = new User(
			"testuser",
			testEmail,
			"test_hash"
		);

		User savedUser = userRepository.save(user);

		Link link = new Link(
			"testlink123",
			"https://example.com",
			null,
			savedUser
		);

		Link savedLink = linkRepository.save(link);
		Link retrievedLink = linkRepository.findById(savedLink.getId())
			.orElseThrow();

		assertNotNull(savedLink.getId());
		assertEquals("testlink123", savedLink.getCode());
		assertEquals("testlink123", retrievedLink.getCode());

		assertEquals(savedUser.getId(), retrievedLink.getUser().getId());
	}
}
