package com.latecnologiaavanza;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.latecnologiaavanza.entities.Cliente;
import com.latecnologiaavanza.repository.ClienteRepository;

@SpringBootApplication
public class ClienteFrontendThymeleafApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClienteFrontendThymeleafApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(ClienteRepository clienteRepository) {
		return args -> {
			clienteRepository.save(Cliente.builder().nombre("Christian").email("c1@gmail.com").build());
			clienteRepository.save(Cliente.builder().nombre("Julen").email("j1@gmail.com").build());
			clienteRepository.save(Cliente.builder().nombre("Biaggio").email("b1@gmail.com").build());
		};
	}

}
