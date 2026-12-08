package demo.notes;

import org.junit.jupiter.api.Test;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.web.client.RestClient;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class NotesApplicationTest {

	@LocalServerPort
	private int port;

	@Test
	void testNotesWorkflow() {
		RestClient notes = RestClient.create("http://localhost:" + this.port);

		notes.post().uri("/notes").body("The standup is at 09:30.").retrieve().toBodilessEntity();

		assertThat(notes.get().uri("/notes").retrieve().body(String.class)).contains("The standup is at 09:30.");
	}

}
