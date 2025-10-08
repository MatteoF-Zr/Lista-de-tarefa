package com.listatarefa.tarefa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TarefaApplication {

	public static void main(String[] args) {
		SpringApplication.run(TarefaApplication.class, args);
		System.out.println("sistema iniciado!!!!!");
		System.out.println("Acesse: http://localhost:8080");
	}

}
