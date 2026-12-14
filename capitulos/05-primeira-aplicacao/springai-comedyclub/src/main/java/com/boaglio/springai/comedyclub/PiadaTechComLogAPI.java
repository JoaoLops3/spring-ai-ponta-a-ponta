package com.boaglio.springai.comedyclub;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PiadaTechComLogAPI {

	private final ChatClient.Builder chatClient;

	// Advisor intercepta o ciclo do prompt para registrar pedido e resposta.
	// O log só aparece com o nível DEBUG do pacote advisor.
	private final SimpleLoggerAdvisor customLogger = SimpleLoggerAdvisor.builder()
			.requestToString(request -> "Request: " + request.prompt().getUserMessage())
			.responseToString(response -> "Response: " + response.getResults())
			.build();

	public PiadaTechComLogAPI(ChatClient.Builder chatClient) {
		this.chatClient = chatClient;
	}

	@GetMapping("/api/nova-piada-tech-com-log")
	public String piadaTechComLog() {
		return chatClient
				.build()
				.prompt()
				.advisors(customLogger)
				.user("Write a short tech joke in Portuguese")
				.call()
				.content();
	}

}
