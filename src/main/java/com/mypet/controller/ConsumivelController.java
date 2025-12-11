package com.mypet.controller;

import java.util.HashMap;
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mypet.dto.ConsumivelDto;
import com.mypet.modelo.Consumivel;
import com.mypet.repository.ConsumivelRepository;

import jakarta.validation.Valid;


@RestController
@CrossOrigin("*")
@RequestMapping(value = "/consumivel")
public class ConsumivelController {

    
    @Autowired
    private ConsumivelRepository consumivelRepository;

    @PostMapping("/cadconsumivel")
    public ResponseEntity<?> insert(@Valid @RequestBody ConsumivelDto consumivelDto) {

        Consumivel consumivelExistente = consumivelRepository.findByNome(consumivelDto.getNomeProduto());

        if (consumivelExistente != null) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "Consumivel ja cadastrado");
            return ResponseEntity.badRequest().body(response);
        }

        Consumivel consumivel = consumivelRepository.save( consumivelDto.novoConsumivel());

        Map<String, Object> response = new HashMap<>();
        response.put("id", consumivel.getId());
        response.put("message", "Consumivel cadastrado com sucesso");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping( value = "/delete{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {       
        consumivelRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    
    @GetMapping( value = "/consultaPorNome/{nome}")
    public ResponseEntity<Consumivel> buscarConsumivelPorNome(@PathVariable String nome) {
        Consumivel consumivelBanco =  consumivelRepository.findByNome(nome);
        return ResponseEntity.ok().body(consumivelBanco);
    }
    
    @GetMapping( value = "/consultarPorId/{id}")
    public ResponseEntity<Consumivel> buscarConsumivelPorId(@PathVariable Long id) {
        Optional<Consumivel> consumivelBanco =  consumivelRepository.findById(id);
        return ResponseEntity.ok(consumivelBanco.get());
    }

    @PutMapping(value = "/UpConsumivel/{id}")
    public ResponseEntity<Consumivel> UpConsumivel(@PathVariable long id, @RequestBody ConsumivelDto consumivelDto) {
    Optional<Consumivel> consumivelExistente = consumivelRepository.findById(id);

    if (consumivelExistente.isEmpty()){
        return ResponseEntity.notFound().build();
    }

    Consumivel consumivel = consumivelExistente.get();

    consumivel.setNomeProduto(consumivelDto.getNomeProduto());
    consumivel.setDescricao(consumivelDto.getDescricao());
    consumivel.setPreco(consumivelDto.getPreco());



    Consumivel consumivelAtualizado = consumivelRepository.save(consumivel);

    return ResponseEntity.ok(consumivelAtualizado);

    }
    
        // TRATAR ERROS DE VALIDAÇÃO =)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            erros.put(error.getField(), error.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(erros);
    }
    
}
