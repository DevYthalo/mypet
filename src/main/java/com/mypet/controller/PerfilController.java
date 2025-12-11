package com.mypet.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.mypet.dto.PerfilDto;
import com.mypet.modelo.Perfil;
import com.mypet.repository.PerfilRepository;


@RestController
@CrossOrigin("*")
@RequestMapping(value = "/perfil")
public class PerfilController {

  @Autowired
  private PerfilRepository perfilRepository;

  @PostMapping(value = "/inserir")
  public ResponseEntity<?> insert(@RequestBody PerfilDto perfilDto) {
    Perfil perfil = perfilDto.novoPerfil();
    System.out.println(perfil.toString());
    URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
        .path("/{id}")
        .buildAndExpand(perfil.getId())
        .toUri();
    perfilRepository.save(perfil);
    return ResponseEntity.created(uri).body(perfil);
  }

  
}
