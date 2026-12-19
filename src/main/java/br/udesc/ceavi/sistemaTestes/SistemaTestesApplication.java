package br.udesc.ceavi.sistemaTestes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SistemaTestesApplication {

    public static void main(String[] args) {
        SpringApplication.run(SistemaTestesApplication.class, args);
        System.out.println("  Sistema de Testes - UDESC CEAVI");
        System.out.println("  Servidor rodando em: http://localhost:8080");
    }
}
