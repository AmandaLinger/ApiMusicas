package com.amandaLinger.ApiMusicas;

import com.amandaLinger.ApiMusicas.principal.Principal;
import com.amandaLinger.ApiMusicas.repository.ArtistaRepository;
import com.amandaLinger.ApiMusicas.service.GeminiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApiMusicasApplication implements CommandLineRunner {

	@Autowired
	private ArtistaRepository repositorio;

	@Autowired
	private GeminiService geminiService;

	public static void main(String[] args) {
		SpringApplication.run(ApiMusicasApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Principal principal = new Principal(repositorio, geminiService);
		principal.exibeMenu();
	}
}
