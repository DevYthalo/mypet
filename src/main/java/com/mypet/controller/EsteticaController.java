// package com.mypet.controller;

// import java.util.HashMap;
// import java.util.Map;


// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import com.mypet.dto.EsteticaDto;
// import com.mypet.modelo.Estetica;
// import com.mypet.repository.EsteticaRepository;

// import jakarta.validation.Valid;

// @RestController
// @CrossOrigin("*")
// @RequestMapping(value = "/estetica")
// public class EsteticaController {

//     @Autowired
//     private EsteticaRepository esteticaRepository;

//     @PostMapping("/insert")
//     public ResponseEntity<?> insert(@Valid @RequestBody EsteticaDto esteticaDto) {
        
//         Estetica esteticaexistente = esteticaRepository.findByNome(esteticaDto.getNomeServico());

//         if (esteticaexistente != null) {
//             Map<String, String> response = new HashMap<>();
//             response.put("message", "Professor já cadastrado");
//             return ResponseEntity.badRequest().body(response);
//         }
//     }
// } 

