package com.thiago.agndamento;

import org.springframework.boot.SpringApplication;//importa classe q inicia spring boot
import org.springframework.boot.autoconfigure.SpringBootApplication;//importa anotação principal do projeto
import org.springframework.scheduling.annotation.EnableScheduling;//importa recurso de agendamento automático

@SpringBootApplication//marca essa classe como a principal
@EnableScheduling//sem isso o @Scheduled não funciona
public class AgendamentoApplication {

	public static void main(String[] args) {
		SpringApplication.run(AgendamentoApplication.class, args);
	}//liga a aplicação Spring Boot

}
