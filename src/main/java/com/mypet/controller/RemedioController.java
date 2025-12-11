package com.mypet.controller;

import java.net.URI;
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.mypet.dto.RemedioDto;
import com.mypet.modelo.Remedio;
import com.mypet.repository.RemedioRepository;

import jakarta.validation.Valid;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "/remedio")
public class RemedioController {

    @Autowired
    private RemedioRepository remedioRepository;

    @GetMapping(value = "/listaRemedio")
    public List<Remedio> findAll(){
        return remedioRepository.findAll();
    }

    //insert
    @PostMapping("/cadRemedio")
public ResponseEntity<?> cadRemedio(@Valid @RequestBody RemedioDto remedioDto) {

    // Verifica se já existe um remédio com o mesmo nome
    Remedio remedioExistente = remedioRepository.findByNomeRemedio(remedioDto.getNomeRemedio());

    if (remedioExistente != null) {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Remédio já cadastrado");
        return ResponseEntity.badRequest().body(response); // <-- status 400
    }

    // Cria e salva o novo remédio
    Remedio remedio = remedioRepository.save(remedioDto.novoRemedio());

    // Monta a resposta de sucesso
    Map<String, Object> response = new HashMap<>();
    response.put("id", remedio.getId());
    response.put("message", "Remédio cadastrado com sucesso");

    return ResponseEntity.ok(response);
}

    //delete
    @DeleteMapping(value = "/delRemedio/{id}")
    public ResponseEntity<Void> delRemedio(@PathVariable @Valid Long id) {
        remedioRepository.deleteById(id); 
        return ResponseEntity.noContent().build();
    }

    //buscar por id
    @GetMapping(value = "/achar/{id}")
    public ResponseEntity<Remedio> findById(@PathVariable @Valid Long id) {
        Optional<Remedio> remedioBank = remedioRepository.findById(id); 
        return remedioBank.map(ResponseEntity::ok)
                       .orElseGet(() -> ResponseEntity.notFound().build());
    }

    //buscar por nome
    @GetMapping(value = "/buscarPorNome/{nomeRemedio}")
    public ResponseEntity<Remedio> buscarPorNome(@PathVariable @Valid String nomeRemedio) {
        Remedio remedio = remedioRepository.findByNomeRemedio(nomeRemedio);
        if (remedio == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(remedio);
    }

    //atualizar
    @PutMapping(value = "/UpRemedio/{id}")
    public ResponseEntity<Remedio> UpRemedio(@PathVariable long id, @RequestBody @Valid RemedioDto remedioDto) {
    Optional<Remedio> remedioExistente = remedioRepository.findById(id);

    if (remedioExistente.isEmpty()){
        return ResponseEntity.notFound().build();
    }

    Remedio remedio = remedioExistente.get();

    remedio.setNomeRemedio(remedioDto.getNomeRemedio());
    remedio.setDescricao(remedioDto.getDescricao());
    remedio.setPreco(remedioDto.getPreco());
    

    Remedio remedioAtualizado = remedioRepository.save(remedio);

    return ResponseEntity.ok(remedioAtualizado);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            erros.put(error.getField(), error.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(erros);
    }
    
}
