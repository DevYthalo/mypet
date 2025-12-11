package com.mypet.controller;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.mypet.dto.ResponsavelDto;
import com.mypet.modelo.Responsavel;
import com.mypet.repository.EnderecoRepository;
import com.mypet.repository.LoginRepository;
import com.mypet.repository.ResponsavelRepository;

import jakarta.validation.Valid;



@RestController
@CrossOrigin("*")
@RequestMapping("/responsavel")
public class ResponsavelController {

    @Autowired
    private ResponsavelRepository responsavelRepository;
  
    @Autowired
    private EmailService emailService;

    
    // LISTAR TODOS
    @GetMapping( value = "/lista")
    public List<Responsavel> listarTodos() {
        return responsavelRepository.findAll();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Responsavel> buscarPorId(@PathVariable Long id) {
        Optional <Responsavel> responsavel = responsavelRepository.findById(id);
        return responsavel.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // BUSCAR POR NOME
    @PostMapping("/buscarPorNome")
    public ResponseEntity<?> buscarPorNome(@RequestBody ResponsavelDto responsavelDto) {

        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println(responsavelDto.toString());
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println(responsavelDto.getNome());
        System.out.println("===============================================");


        Responsavel responsavel = responsavelRepository.findByNome(responsavelDto.getNome());

        if (responsavel == null) {
            Map<String, String> response = new HashMap<>();
            response.put("mensagem", "Responsável não encontrado");
            return ResponseEntity.badRequest().body(response); // <-- status 400
        }
      
        return ResponseEntity.ok(responsavel);
    }

    
    // CADASTRAR RESPONSÁVEL
    
    @PostMapping("/cadresponsavel")
    public ResponseEntity<?> cadresponsavel( @Valid @RequestBody ResponsavelDto responsavelDto) {

        Responsavel responsavelExistente = responsavelRepository.findByEmail(responsavelDto.getEmail());

        if (responsavelExistente != null) {
            Map<String, String> response = new HashMap<>();
            response.put("mensagem", "Responsável já cadastrada");
            return ResponseEntity.badRequest().body(response); // <-- status 400
        }

        Responsavel responsavel = responsavelRepository.save( responsavelDto.novoResponsavel());
        
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                                    .path("/{id}")
                                    .buildAndExpand(responsavel.getId())
                                    .toUri();
                            return ResponseEntity.created(uri).body(responsavel);

    }
     
    // ATUALIZAR RESPONSÁVEL
    @PostMapping("/alterar")
    public ResponseEntity<?> alterar(@Valid @RequestBody ResponsavelDto responsavelDto) {

        Optional<Responsavel> responsavelOptional = responsavelRepository.findById(responsavelDto.getId());

        if (!responsavelOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Responsavel responsavel = responsavelOptional.get();
        responsavel.setNome(responsavelDto.getNome());
        responsavel.setEmail(responsavelDto.getEmail());
        responsavel.setTelefone(responsavelDto.getTelefone());
        responsavel.setSenha(responsavelDto.getSenha());

        responsavelRepository.save(responsavel);

        if (responsavel != null) {
            Map<String, String> response = new HashMap<>();
            response.put("mensagem", "Responsável alterado com sucesso");
            return ResponseEntity.badRequest().body(response); // <-- status 400
        }

        return ResponseEntity.ok(responsavel);
    }

    // DELETAR RESPONSÁVEL
    @PostMapping("/deletar")
    public ResponseEntity<?> deletar(@Valid @RequestBody ResponsavelDto responsavelDto) {

        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println(responsavelDto.toString());
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println(responsavelDto.getNome());
        System.out.println("===============================================");


        
        if (!responsavelRepository.existsById(responsavelDto.getId())) {
            return ResponseEntity.notFound().build();
        } else {
            responsavelRepository.deleteById(responsavelDto.getId());
        }

       
        Map<String, String> response = new HashMap<>();
        response.put("mensagem", "Responsável deletado com sucesso");
        return ResponseEntity.badRequest().body(response); // <-- status 400       

      
    }
}
