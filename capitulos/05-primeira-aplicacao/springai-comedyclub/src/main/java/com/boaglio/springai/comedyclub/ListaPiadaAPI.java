package com.boaglio.springai.comedyclub;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ListaPiadaAPI {

	private final ChatClient.Builder chatClient;

	public ListaPiadaAPI(ChatClient.Builder chatClient) {
		this.chatClient = chatClient;
	}

	@GetMapping("/api/lista-piadas")
	public List<Piada> listaPiadas() {
		// Sem entity(), cada chamada devolve um texto com formato diferente.
		// A lista de Piada obriga o JSON a repetir a chave "piada".
		return chatClient
				.build()
				.prompt()
				.user("Write four short jokes in Portuguese")
				.call()
				.entity(new ParameterizedTypeReference<>() {
				});
	}

}
