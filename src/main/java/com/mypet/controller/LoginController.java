package com.mypet.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mypet.dto.LoginDto;
import com.mypet.modelo.Login;
import com.mypet.repository.LoginRepository;

@RestController
@CrossOrigin("*") // Permite o acesso de outros domínios
@RequestMapping("/login") // URL base para as operações de login
public class LoginController {

    @Autowired
    private LoginRepository loginRepository;

    // LISTAR TODOS OS LOGIN
    @GetMapping
    public List<Login> findAll() {
        return loginRepository.findAll();
    }

    // BUSCAR LOGIN POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Login> buscarPorId(@PathVariable Long id) {
        Optional<Login> login = loginRepository.findById(id);
        return login.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }

    // BUSCAR LOGIN POR EMAIL
    @GetMapping("/email/{email}")
    public ResponseEntity<List<Login>> buscarPorEmail(@PathVariable String email) {
        List<Login> logins = loginRepository.findByEmail(email);

        if (logins.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(logins);
    }

    // ATUALIZAR LOGIN
    @PutMapping("/{id}")
    public ResponseEntity<Login> update(@PathVariable Long id, @RequestBody LoginDto loginDto) {
        Optional<Login> loginOptional = loginRepository.findById(id);

        if (loginOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Login login = loginOptional.get();
        login.setEmail(loginDto.getEmail());
        login.setSenha(loginDto.getSenha());

        Login loginAtualizado = loginRepository.save(login);
        return ResponseEntity.ok(loginAtualizado);
    }

    // DELETAR LOGIN
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        if (!loginRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        loginRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

     // TRATAR ERROS DE VALIDAÇÃO
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            erros.put(error.getField(), error.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(erros);
    }
}
