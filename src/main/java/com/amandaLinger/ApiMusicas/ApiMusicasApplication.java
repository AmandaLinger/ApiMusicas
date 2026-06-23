package com.amandaLinger.ApiMusicas;

import com.amandaLinger.ApiMusicas.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApiMusicasApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ApiMusicasApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal();
		principal.exibeMenu();
	}
}
