package com.mypet.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.mypet.dto.CadastroProdutoDto;
import com.mypet.modelo.CadastroProduto;
import com.mypet.repository.CadastroProdutoRepository;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/produtos")
public class CadastroProdutoController {

    private final CadastroProdutoRepository repository;

    public CadastroProdutoController(CadastroProdutoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public CadastroProduto criarProduto(@RequestBody CadastroProduto novoProduto) {
        return repository.save(novoProduto);
    }

    @GetMapping
    public List<CadastroProduto> listarTodos() {
        return repository.findAll();
    }
}
