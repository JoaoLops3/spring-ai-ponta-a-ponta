package com.boaglio.springai.totaltranslator;

import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TotalTranslatorApplication {

	// O PDF usa void main() de instância. O spring-boot:run do Boot 3.5.11
	// só sobe se o main for estático.
	static void main(String[] args) {
		SpringApplication.run(TotalTranslatorApplication.class, args);
	}

	@Bean
	public ChatMemory inMemoryChatMemory() {
		// Some no restart. O capítulo usa isso para mostrar a conversa que ainda não foi para o banco.
		return MessageWindowChatMemory.builder()
				.chatMemoryRepository(new InMemoryChatMemoryRepository())
				.maxMessages(20)
				.build();
	}

	@Bean
	public ChatMemory jdbcChatMemory(JdbcChatMemoryRepository repository) {
		// O modelo recebe no máximo 30 mensagens. O que passar disso fica na tabela e não é apagado sozinho.
		return MessageWindowChatMemory.builder()
				.chatMemoryRepository(repository)
				.maxMessages(30)
				.build();
	}

}
