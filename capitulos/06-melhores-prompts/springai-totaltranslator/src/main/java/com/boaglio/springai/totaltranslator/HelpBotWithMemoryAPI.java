package com.boaglio.springai.totaltranslator;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelpBotWithMemoryAPI {

	private final ChatClient chatClient;
	private final ChatMemory chatMemory;

	private final String system = """
			Besides the user message also inform that we have
			APIs that can translate text from English
			or Spanish to Portuguese.
			""";

	public HelpBotWithMemoryAPI(
			ChatClient.Builder chatClient,
			@Qualifier("inMemoryChatMemory") ChatMemory chatMemory) {
		this.chatMemory = chatMemory;
		this.chatClient = chatClient
				.defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
				.defaultSystem(system)
				.build();
	}

	@GetMapping("/api/ajuda/{usuario}")
	String pergunta(@PathVariable String usuario, @RequestParam String pergunta) {
		// O usuário separa as conversas. Sem esse id, todo mundo cairia no mesmo histórico.
		return this.chatClient
				.prompt()
				.user(pergunta)
				.advisors(p -> p.param(ChatMemory.CONVERSATION_ID, usuario))
				.call()
				.content();
	}

}
