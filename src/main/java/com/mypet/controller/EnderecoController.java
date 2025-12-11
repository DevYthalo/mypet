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

import com.mypet.dto.EnderecoDto;
import com.mypet.modelo.Endereco;
import com.mypet.repository.EnderecoRepository;

@CrossOrigin("*")
@RestController
@RequestMapping(value = "/endereco")
public class EnderecoController {

    @Autowired
    private EnderecoRepository enderecoRepository;

    // LISTAR TODOS OS ENDEREÇOS
    @GetMapping(value = "/listaEndereco")
    public List<Endereco> findAll() {
        return enderecoRepository.findAll();
    }

    // CADASTRAR NOVO ENDEREÇO
    @PostMapping(value = "/cadendereco")
    public ResponseEntity<?> cadendereco(@RequestBody EnderecoDto enderecoDto) {
        Endereco enderecoDoBanco = enderecoRepository.findByEndereco(
                enderecoDto.getRua(),
                enderecoDto.getBairro(),
                enderecoDto.getNumero()
        );

       

        if (enderecoDto.getRua().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("O campo 'Rua' deve ser preenchido.");
        }

        if (enderecoDto.getNumero().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("O campo 'Número' deve ser preenchido.");
        }

        if (enderecoDto.getBairro().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("O campo 'Bairro' deve ser preenchido.");
        }

        if (enderecoDto.getCidade().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("O campo 'Cidade' deve ser preenchido.");
        }

        if (enderecoDto.getCep().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("O campo 'CEP' deve ser preenchido.");
        }

        if (enderecoDto.getComplemento().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("O campo 'Complemento' deve ser preenchido.");
        }

        if (enderecoDoBanco != null) {
            return ResponseEntity.badRequest().body("Endereço já existe, tente novamente.");
        } else {
            enderecoDoBanco = enderecoRepository.save(enderecoDto.novoEndereco());
        }

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(enderecoDoBanco.getId())
                .toUri();

        return ResponseEntity.created(uri).body(enderecoDoBanco);
    }

    // DELETAR ENDEREÇO POR ID
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        enderecoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // BUSCAR ENDEREÇO POR ID
    @GetMapping(value = "/findById/{id}")
    public ResponseEntity<Endereco> findById(@PathVariable Long id) {
        Optional<Endereco> enderecoBank = enderecoRepository.findById(id);

        return enderecoBank.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ATUALIZAR ENDEREÇO
    @PutMapping(value = "/UpEndereco/{id}")
    public ResponseEntity<Endereco> upEndereco(@PathVariable long id, @RequestBody EnderecoDto enderecoDto) {
        Optional<Endereco> enderecoExistente = enderecoRepository.findById(id);

        if (enderecoExistente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Endereco endereco = enderecoExistente.get();
        endereco.setRua(enderecoDto.getRua());
        endereco.setNumero(enderecoDto.getNumero());
        endereco.setBairro(enderecoDto.getBairro());
        endereco.setCidade(enderecoDto.getCidade());
        endereco.setCep(enderecoDto.getCep());
        endereco.setComplemento(enderecoDto.getComplemento());

        Endereco enderecoAtualizado = enderecoRepository.save(endereco);

        return ResponseEntity.ok(enderecoAtualizado);
    }

    // BUSCAR ENDEREÇO POR RUA
    @GetMapping(value = "/rua/{rua}")
    public ResponseEntity<Endereco> findByRua(@PathVariable String rua) {
        Optional<Endereco> enderecoBank = enderecoRepository.findByRua(rua);
        return enderecoBank.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // BUSCAR ENDEREÇO POR BAIRRO
    @GetMapping(value = "/bairro/{bairro}")
    public ResponseEntity<Endereco> findByBairro(@PathVariable String bairro) {
        Optional<Endereco> enderecoBank = enderecoRepository.findByBairro(bairro);
        return enderecoBank.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // BUSCAR ENDEREÇO POR CIDADE
    @GetMapping(value = "/cidade/{cidade}")
    public ResponseEntity<Endereco> findByCidade(@PathVariable String cidade) {
        Optional<Endereco> enderecoBank = enderecoRepository.findByCidade(cidade);
        return enderecoBank.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // BUSCAR ENDEREÇO POR RUA, BAIRRO E NÚMERO
    @GetMapping(value = "/{rua}/{bairro}/{numero}")
    public ResponseEntity<Endereco> findByEnd(
            @PathVariable String rua,
            @PathVariable String bairro,
            @PathVariable String numero) {

        Optional<Endereco> enderecoBank = enderecoRepository.findByEnd(rua, bairro, numero);

        return enderecoBank.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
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
