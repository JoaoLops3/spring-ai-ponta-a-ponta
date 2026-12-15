package com.boaglio.springai.twingpt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TwinGPTApplication {

	// O PDF usa void main() de instância. O spring-boot:run do Boot 3.5.11
	// só sobe se o main for estático.
	static void main(String[] args) {
		SpringApplication.run(TwinGPTApplication.class, args);
	}

}
