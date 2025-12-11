package com.mypet.controller;

import com.mypet.dto.LoginDto;
import com.mypet.modelo.Responsavel;
import com.mypet.repository.ResponsavelRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@RestController
@CrossOrigin("*")
@RequestMapping("/auth") // URL base para autenticação
public class AuthController {

    @Autowired
    private ResponsavelRepository responsavelRepository; // Injeção do repositório

    // Endpoint para realizar o login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto loginDto) {

        System.out.println("=============================================");
        System.out.println(loginDto.toString());
        System.out.println("=============================================");

        // Buscar o responsável pelo email e senha fornecidos
        Optional<Responsavel> responsavelOptional = 
                responsavelRepository.findBySenhaEmail(loginDto.getEmail(), loginDto.getSenha());

        // Se o responsável não for encontrado
        if (responsavelOptional.isEmpty()) {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "usuario nao existe");
            return ResponseEntity.ok(response);
        }

        Responsavel responsavel = responsavelOptional.get();

        // Comparar as senhas (considerando que as senhas estão em texto claro)
        if (responsavel.getSenha().equals(loginDto.getSenha())) {
            Map<String, Object> response = new HashMap<>();
            response.put("id", responsavel.getId());
            return ResponseEntity.ok(response);
        } else {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "senha ou email incorreto");
            return ResponseEntity.ok(response);
        }
    }

    // Endpoint para logout
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        session.invalidate();
        Map<String, Object> response = new HashMap<>();
        response.put("message", "logout realizado");
        return ResponseEntity.ok(response);
    }
}
