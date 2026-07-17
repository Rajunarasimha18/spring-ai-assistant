package com.spring.aiassistant.chathistory;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AiServiceImpl {

	private final ChatClient chatClient;

	@Autowired
	public AiServiceImpl(ChatClient.Builder chatClientBuilder) {
		this.chatClient = chatClientBuilder.build();
	}

	public String askAi(String question) {
		return chatClient.prompt().user(question).call().content();
	}

}
