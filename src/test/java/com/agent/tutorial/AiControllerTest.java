package com.agent.tutorial;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.ai.chat.client.ChatClient;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

class AiControllerTest {

	@Test
	void chatReturnsGeneratedAnswerForKevinQuery() throws Exception {
		ChatClient.Builder chatClientBuilder = Mockito.mock(ChatClient.Builder.class);
		ChatClient chatClient = Mockito.mock(ChatClient.class, Mockito.RETURNS_DEEP_STUBS);
		when(chatClientBuilder.build()).thenReturn(chatClient);

		String query = "Who is Kevin from Home Alone?";
		String response = "Kevin McCallister is the clever, mischievous kid left home alone in the Home Alone films.";
		when(chatClient.prompt().user(query).call().content()).thenReturn(response);

		AiController controller = new AiController(chatClientBuilder);
		String body = controller.chat(query);

		assertTrue(body.contains("Kevin"));
		assertTrue(body.contains("Home Alone"));
		assertTrue(body.contains("kid"));
		if (body.split("\\s+").length <= 4) {
			throw new AssertionError("Expected an LLM-style response with multiple words.");
		}
	}
}
