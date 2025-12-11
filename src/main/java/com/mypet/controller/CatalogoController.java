package com.mypet.controller;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Optional;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import com.mypet.dto.CatalogoDto;
import com.mypet.modelo.Catalogo;
import com.mypet.repository.CatalogoRepository;

@RestController
@RequestMapping("/catalogo")
@CrossOrigin("*")
public class CatalogoController {

    @Autowired
    private CatalogoRepository catalogoRepository;

    // Inserir novo item no catálogo
    @PostMapping("/insert")
    public ResponseEntity<?> insert(@Valid @RequestBody CatalogoDto catalogoDto) {
        List<Catalogo> existentes = catalogoRepository.findByItemContainingIgnoreCase(catalogoDto.getItem());
        if (!existentes.isEmpty()) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "Item já cadastrado");
            return ResponseEntity.badRequest().body(response);
        }

        Catalogo catalogo = catalogoRepository.save(catalogoDto.toCatalogo());

        Map<String, Object> response = new HashMap<>();
        response.put("id", catalogo.getId());
        response.put("message", "Item cadastrado com sucesso");
        return ResponseEntity.ok(response);
    }

    // Atualizar item existente
    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody CatalogoDto catalogoDto) {
        Optional<Catalogo> catalogoExistente = catalogoRepository.findById(id);
        if (catalogoExistente.isEmpty()) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "Item não encontrado");
            return ResponseEntity.notFound().build();
        }

        Catalogo catalogo = catalogoExistente.get();
        catalogo.setItem(catalogoDto.getItem());
        catalogo.setDisponivel(catalogoDto.getDisponivel());

        catalogoRepository.save(catalogo);

        Map<String, Object> response = new HashMap<>();
        response.put("id", catalogo.getId());
        response.put("message", "Item atualizado com sucesso");
        return ResponseEntity.ok(response);
    }

    // Listar todos os itens do catálogo
    @GetMapping("/listacatalogo")
    public List<Catalogo> findAll() {
        return catalogoRepository.findAll();
    }

    // Buscar item por ID
    @GetMapping("/{id}")
    public ResponseEntity<Catalogo> buscarPorId(@PathVariable Long id) {
        Optional<Catalogo> catalogo = catalogoRepository.findById(id);
        return catalogo.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Buscar item por nome
    @GetMapping("/buscaPorNome/{item}")
    public ResponseEntity<List<Catalogo>> findByItem(@PathVariable String item) {
        List<Catalogo> catalogos = catalogoRepository.findByItemContainingIgnoreCase(item);
        return ResponseEntity.ok(catalogos);
    }

    // Buscar itens por disponibilidade
    @GetMapping("/disponivel/{disponivel}")
    public ResponseEntity<List<Catalogo>> findByDisponivel(@PathVariable boolean disponivel) {
        List<Catalogo> catalogos = catalogoRepository.findByDisponivel(disponivel);
        return ResponseEntity.ok(catalogos);
    }

    // Deletar item do catálogo
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Optional<Catalogo> catalogoExistente = catalogoRepository.findById(id);
        if (catalogoExistente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        catalogoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Tratamento de erros de validação do DTO
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            erros.put(error.getField(), error.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(erros);
    }
}
