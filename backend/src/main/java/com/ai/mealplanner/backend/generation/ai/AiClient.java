package com.ai.mealplanner.backend.generation.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class AiClient {

	private final ChatClient chatClient;

	public AiClient(ChatClient.Builder builder) {
		this.chatClient = builder.build();
	}

	public String chat(String prompt) {
		return chatClient
			.prompt()
			.user(prompt)
			.call()
			.content();
	}
}


