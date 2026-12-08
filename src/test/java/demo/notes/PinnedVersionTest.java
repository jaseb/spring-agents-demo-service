package demo.notes;

import org.junit.jupiter.api.Test;

import org.springframework.boot.SpringBootVersion;

import static org.assertj.core.api.Assertions.assertThat;

// This branch must stay on Spring Boot 4.1: an upgrade makes its build fail.
class PinnedVersionTest {

	@Test
	void testPinnedVersion() {
		assertThat(SpringBootVersion.getVersion()).startsWith("4.1.");
	}

}
