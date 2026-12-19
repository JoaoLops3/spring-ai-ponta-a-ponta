package com.boaglio.cinema;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CinemaApplication {

	// O PDF usa void main() de instância. O spring-boot:run do Boot 3.5.11
	// só sobe se o main for estático; sem static o plugin não acha a classe.
	static void main(String[] args) {
		SpringApplication.run(CinemaApplication.class, args);
	}

}
