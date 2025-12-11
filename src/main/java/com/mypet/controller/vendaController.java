package com.mypet.controller;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.mypet.dto.VendaDto;
import com.mypet.modelo.Venda;
import com.mypet.repository.VendaRepository;

import jakarta.validation.Valid;

@RestController
@CrossOrigin("*")
@RequestMapping("/venda")
public class vendaController {

    @Autowired
    private VendaRepository vendaRepository;

    // LISTAR TODAS
    @GetMapping
    public List<Venda> listarTodas() {
        return vendaRepository.findAll();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Venda> buscarPorId(@PathVariable Long id) {
        Optional<Venda> venda = vendaRepository.findById(id);
        return venda.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // BUSCAR POR LOJA
    @GetMapping("/loja/{loja}")
    public ResponseEntity<List<Venda>> buscarPorLoja(@PathVariable String loja) {
        List<Venda> vendas = vendaRepository.findByLoja(loja);
        if (vendas.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(vendas);
    }

    // CADASTRAR NOVA VENDA
    @PostMapping("/cadvenda")
    public ResponseEntity<?> cadastrar(@RequestBody @Validated VendaDto vendaDto) {

        // evita duplicidade pelo mesmo dado (exemplo: data + loja)
        Optional<Venda> vendaExistente = vendaRepository.findByLojaAndDataCompra(
                vendaDto.getLoja(), vendaDto.getDataCompra());

        if (vendaExistente.isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(vendaExistente.get());
        }

        //vendaaaa

        Venda novaVenda = vendaDto.novoVenda();
        Venda vendaSalva = vendaRepository.save(novaVenda);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(vendaSalva.getId())
                .toUri();

        return ResponseEntity.created(uri).body(vendaSalva);
    }

    // ATUALIZAR VENDA
    @PutMapping("/{id}")
    public ResponseEntity<Venda> atualizar(@PathVariable Long id, @RequestBody VendaDto dto) {
        Optional<Venda> vendaOptional = vendaRepository.findById(id);

        if (!vendaOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Venda venda = vendaOptional.get();
        venda.setLoja(dto.getLoja());
        venda.setValorItem(dto.getValorItem());
        venda.setValorTotal(dto.getValorTotal());
        venda.setDataCompra(dto.getDataCompra());
        venda.setStatus(dto.getStatus());

        vendaRepository.save(venda);
        return ResponseEntity.ok(venda);
    }

    // DELETAR VENDA
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        if (!vendaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        vendaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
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