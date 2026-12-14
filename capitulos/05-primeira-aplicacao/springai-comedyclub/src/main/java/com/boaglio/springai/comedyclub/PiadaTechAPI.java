package com.boaglio.springai.comedyclub;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class PiadaTechAPI {

	private final ChatClient.Builder chatClient;

	public PiadaTechAPI(ChatClient.Builder chatClient) {
		// O builder existe para cada chamada montar o próprio chat.
		// Um ChatClient já construído ficaria preso à primeira configuração.
		this.chatClient = chatClient;
	}

	@GetMapping("/api/nova-piada-tech1")
	public String piadaTech1() {
		return chatClient
				.build()
				.prompt("Conte uma piada de tecnologia")
				.call()
				.content();
	}

	@GetMapping("/api/nova-piada-tech2")
	public String piadaTech2() {
		// Prompt fixo em inglês: o modelo foi treinado sobretudo nesse idioma.
		return chatClient
				.build()
				.prompt()
				.user("Write a tech joke in Portuguese")
				.call()
				.content();
	}

	@GetMapping("/api/nova-piada-tech3")
	public ChatResponse piadaTech3() {
		// content() devolve só o texto. ChatResponse traz modelo e tokens.
		return chatClient
				.build()
				.prompt()
				.user("Write a tech joke in Portuguese")
				.call()
				.chatResponse();
	}

	@GetMapping("/api/nova-piada-tech4")
	public Flux<String> piadaTech4() {
		return chatClient
				.build()
				.prompt()
				.user("Write a tech joke in Portuguese - repeat 3 times")
				.stream()
				.content();
	}

}
