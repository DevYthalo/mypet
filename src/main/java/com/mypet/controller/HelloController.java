package com.mypet.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {
    
    /**
     * Método que devolve uma mensagem simples.
     * A requisição será feita pelo frontend através da URL do ngrok.
     */
    @GetMapping("/hello")
    public String dizerOla() {
        // Log para confirmar que a requisição chegou
        System.out.println("Requisição GET recebida no endpoint /api/hello!");
        
        return "Olá do Spring Boot! Conexão via ngrok bem-sucedida.";
    }
}

