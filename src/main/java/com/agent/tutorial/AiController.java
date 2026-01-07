package com.agent.tutorial;

import org.springframework.ai.chat.client.ChatClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AiController.class);
	private final ChatClient chatClient;

	public AiController(ChatClient.Builder chatClientBuilder) {
		this.chatClient = chatClientBuilder.build();
	}

	@GetMapping("/chat")
	public String chat(@RequestParam("q") String query) {
		LOGGER.info("Sending query to AI: {}", query);
		var response = chatClient.prompt()
			.user(query)
			.call();
		String content = response.content();
		LOGGER.info("AI response: {}", content);
		return content;
	}
}
