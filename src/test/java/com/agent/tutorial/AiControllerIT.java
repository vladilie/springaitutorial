package com.agent.tutorial;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@EnabledIfSystemProperty(named = "ollama.it", matches = "true")
class AiControllerIT {

	@LocalServerPort
	private int port;

	@Test
	void chatCallsOllama() throws Exception {
		String query = "Who is Kevin from Home Alone?";
		String encodedQuery = URLEncoder.encode(query, StandardCharsets.UTF_8);
		URI uri = new URI("http://localhost:" + port + "/api/ai/chat?q=" + encodedQuery);

		HttpRequest request = HttpRequest.newBuilder(uri).GET().build();
		HttpResponse<String> response = HttpClient.newHttpClient()
			.send(request, HttpResponse.BodyHandlers.ofString());

		assertTrue(response.statusCode() == 200);
		assertTrue(response.body().contains("Kevin"));
		assertTrue(response.body().contains("Home Alone"));
	}
}
