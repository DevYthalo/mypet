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
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.mypet.dto.EstoqueDto;
import com.mypet.modelo.Estoque;
import com.mypet.repository.EstoqueRepository;

import jakarta.validation.Valid;


@RestController
@CrossOrigin("*")
@RequestMapping(value = "/estoque")
public class EstoqueController{

    @Autowired
    private EstoqueRepository estoqueRepository;

    @GetMapping(value = "/listaEstoque")
    public List<Estoque> findAll(){
         return estoqueRepository.findAll();
    }

    @PostMapping(value = "/insert")
    public ResponseEntity<?> insert(@RequestBody @Valid EstoqueDto estoqueDto){
        Estoque estoque = estoqueDto.novoEstoque();
        System.out.println(estoque.toString());
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                                        .path("/id")
                                        .buildAndExpand(estoque.getId())
                                        .toUri();
        estoqueRepository.save(estoque);
        return ResponseEntity.created(uri).body(estoque); 

    }
//,hguv
    @DeleteMapping(value = "/deletar/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Valid Long id){
        estoqueRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

     @GetMapping(value    = "/achar/{id}")
    public ResponseEntity<Estoque> findById(@PathVariable @Valid Long id) {
        Optional<Estoque> EstoqueBank = estoqueRepository.findById(id);
        return ResponseEntity.ok(EstoqueBank.get());

    }

    @PutMapping(value = "/UpEstoque/{id}")
    public ResponseEntity<Estoque> UpEstoque(@PathVariable long id, @RequestBody @Valid EstoqueDto estoqueDto) {
    Optional<Estoque> estoqueExistente = estoqueRepository.findById(id);

    if (estoqueExistente.isEmpty()){
        return ResponseEntity.notFound().build();
    }

    Estoque estoque = estoqueExistente.get();

    estoque.setValorUnitario(estoqueDto.getValorUnitario());
    estoque.setQuantidade(estoqueDto.getQuantidade());

    Estoque estoqueAtualizado = estoqueRepository.save(estoque);

    return ResponseEntity.ok(estoqueAtualizado);

    }

    // @GetMapping(value = "/acharPorBairro/{bairro}")
    // public ResponseEntity<Estoque> findByQuantidade(@PathVariable int quantidade ) {
    //     Estoque EstoqueBank = estoqueRepository.findByQuantidade(quantidade);
    //     return ResponseEntity.ok(EstoqueBank);
    // }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            erros.put(error.getField(), error.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(erros);
    }

}