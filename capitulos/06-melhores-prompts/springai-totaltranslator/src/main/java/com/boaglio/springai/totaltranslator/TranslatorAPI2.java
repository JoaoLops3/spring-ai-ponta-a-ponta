package com.boaglio.springai.totaltranslator;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TranslatorAPI2 {

	private final ChatClient.Builder chatClient;

	// Um texto só, com {idioma}, cobre inglês e espanhol sem duplicar a ordem.
	private final String system = """
			You are an AI powered assistant to translate text only.
			Translate everything from Portuguese to {idioma}.
			""";

	public TranslatorAPI2(ChatClient.Builder chatClient) {
		this.chatClient = chatClient;
	}

	@GetMapping("/api2/portugues-para-ingles")
	public String traduzIngles(@RequestParam String texto) {
		return chatClient
				.build()
				.prompt()
				.system(sp -> sp.text(system).params(Map.of("idioma", "English")))
				.user(texto)
				.call()
				.content();
	}

	@GetMapping("/api2/portugues-para-espanhol")
	public String traduzEspanhol(@RequestParam String texto) {
		return chatClient
				.build()
				.prompt()
				.system(sp -> sp.text(system).params(Map.of("idioma", "Spanish")))
				.user(texto)
				.call()
				.content();
	}

}
