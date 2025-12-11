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

import com.mypet.dto.PetDto;
import com.mypet.modelo.Pet;
import com.mypet.modelo.Responsavel;
import com.mypet.repository.PetRespository;
import com.mypet.repository.ResponsavelRepository;

import jakarta.validation.Valid;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "/pet")
public class PetController {

    @Autowired
    private PetRespository petRespository;

    @Autowired
    private ResponsavelRepository responsavelRepository;

    // @PostMapping(value = "/insert")
    // public ResponseEntity<?> insert(@RequestBody PetDto petDto) {
    //     Pet pet = petDto.novoPet();
    //     System.out.println(pet.toString());
    //     URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
    //             .path("/id")
    //             .buildAndExpand(pet.getId())
    //             .toUri();
    //     petRespository.save(pet);
    //     return ResponseEntity.created(uri).body(pet);
    // }

    @PostMapping("/cadpet") // injeção de dependência
    public ResponseEntity<?> cadpet(@RequestBody PetDto petDto ) {
        
        System.out.println("=================================================");
        System.out.println("=================================================");
        System.out.println("=================================================");
        System.out.println(petDto.toString());
        System.out.println("=================================================");
        System.out.println("=================================================");
        System.out.println("=================================================");
            
         // 2) se o veiculo não existe então cria o veiculo
        Responsavel responsavel = responsavelRepository.findById( petDto.getResponsavelDto().getId() )                                    
                        .orElseGet( () -> responsavelRepository.save(petDto.getResponsavelDto().novoResponsavel() ));

        System.out.println("Passou do resposavel");

        // 3) verfica se o veiculo existe (pela lógica do seu repositório)
        return  Optional.ofNullable(                              
                        
           petRespository.findByNomeAndResponsavel( petDto.getNome(), petDto.getResponsavelDto().getId() ) )           
                        
            .map(m -> ResponseEntity.badRequest().body(m))
                        
            .orElseGet( () -> { 
                            
            Pet petNovo = petDto.novoPet();

            petNovo.setResponsavel(responsavel);
                            
            Pet petSalvo = petRespository.save( petNovo );

            URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(petSalvo.getId())
                .toUri();
            return ResponseEntity.created(uri).body(petSalvo);
                            
        });        



    }


    @GetMapping(value = "/listaPet")
    public List<Pet> findAll() {
        return petRespository.findAll();
    }

    @PostMapping("/listarPets")
    public ResponseEntity<?> listarPets(@RequestBody PetDto petDto) {

        if (petDto.getUser() == 0) {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Usuário não logado");
            return ResponseEntity.ok(response);
        }

        List<Pet> pets = petRespository.findByUser(petDto.getUser());

        if (pets.isEmpty()) {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Nenhum pet encontrado para este usuário");
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.ok(pets);
    }

    @DeleteMapping(value = "apagar/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Valid Long id) {
        petRespository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/buscar/{id}")
    public ResponseEntity<Pet> findById(@PathVariable @Valid Long id) {
        Optional<Pet> PetBank = petRespository.findById(id);
        return ResponseEntity.ok(PetBank.get());
    }

    @GetMapping(value = "/buscarPorResponsavel/{responsavel}")
    public ResponseEntity<Pet> findByResponsavel(@PathVariable @Valid String responsavel) {
        Pet PetBank = petRespository.findByResponsavel(responsavel);
        return ResponseEntity.ok(PetBank);

    }

    @GetMapping(value = "/buscarNomePet/{nomePet}")
    public ResponseEntity<Pet> findBynomePet(@PathVariable @Valid String nomePet) {
        Pet PetBank = petRespository.findBynomePet(nomePet);
        return ResponseEntity.ok(PetBank);
    }


    @GetMapping(value = "/buscarPet")
    public ResponseEntity<Pet> findByBuscarPet(@Valid PetDto petDto) {
        Pet PetBank = petRespository.findByBuscarPet(petDto.getNome(), petDto.getRaca());
        return ResponseEntity.ok(PetBank);
    }



        @PutMapping(value = "/UpPet/{id}")
    public ResponseEntity<Pet> UpPet(@PathVariable long id, @RequestBody PetDto petDto) {
    Optional<Pet> petExistente = petRespository.findById(id);

    if (petExistente.isEmpty()){
        return ResponseEntity.notFound().build();
    }

    Pet pet = petExistente.get();

    pet.setNome(petDto.getNome());
    pet.setIdade(petDto.getIdade());
    pet.setRaca(petDto.getRaca());
    pet.setPorte(petDto.getPorte());
    pet.setSexo(petDto.getSexo());
    pet.setCor(petDto.getCor());


    Pet petAtualizado = petRespository.save(pet);

    return ResponseEntity.ok(petAtualizado);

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

