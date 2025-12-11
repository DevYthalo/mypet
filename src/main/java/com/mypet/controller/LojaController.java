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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.mypet.dto.LojaDto;
import com.mypet.modelo.Loja;
import com.mypet.repository.EnderecoRepository;
import com.mypet.repository.LojaRepository;

import jakarta.validation.Valid;


@RestController
@CrossOrigin("*")
@RequestMapping(value = "/loja")
public class LojaController {

    @Autowired
    private LojaRepository lojaRepository;

    @Autowired
    private EnderecoRepository enderecoRepository;

    @GetMapping(value = "/lista")
    public List<Loja> findAll() {
        return lojaRepository.findAll();
    }

    // @PostMapping(value = "/insert")
    // public ResponseEntity<?> insert(@RequestBody LojaDto lojaDto) {
    //     Loja loja = lojaDto.novaLoja(); // Corrigido: método começa com letra minúscula
    //     System.out.println(loja.toString());

    //     lojaRepository.save(loja); // Salvar antes de criar o URI, se o ID for gerado

    //     URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
    //             .path("/{id}")
    //             .buildAndExpand(loja.getId())
    //             .toUri();

    //     return ResponseEntity.created(uri).body(loja);
    // }

    @PostMapping("/cadloja") // injeção de dependência
    public ResponseEntity<?> cadloja(@RequestBody LojaDto lojaDto ) {
        
        System.out.println("===============================================");
        System.out.println("chamou o cadastrar loja");
        System.out.println("===============================================");
        System.out.println( lojaDto.toString());
        System.out.println("===============================================");
        System.out.println("===============================================");          
        
        // 3) verfica se o veiculo existe (pela lógica do seu repositório)
        return  Optional.ofNullable(                              
                        
            lojaRepository.findByNome( lojaDto.getNome() ) )           
                        
            .map(m -> ResponseEntity.badRequest().body(m))
                        
            .orElseGet( () -> { 
                            
            Loja lojaNova = lojaDto.novaLoja();           
                            
            Loja lojaSalva = lojaRepository.save( lojaNova );

            URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(lojaSalva.getId())
                .toUri();
            return ResponseEntity.created(uri).body(lojaSalva);
                            
        });  
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Valid Long id) {
        lojaRepository.deleteById(id); // Corrigido: nome correto
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/achar/{id}")
    public ResponseEntity<Loja> findById(@PathVariable @Valid Long id) {
        Optional<Loja> lojaBank = lojaRepository.findById(id); // Corrigido
        return lojaBank.map(ResponseEntity::ok)
                       .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping(value = "/consultar")
    public ResponseEntity<?> consultar(@RequestBody LojaDto lojaDto) {
        
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println( lojaDto.toString());
        System.out.println("===============================================");
        System.out.println("===============================================");
        
        Loja lojaBanco =  lojaRepository.findByNome( lojaDto.getNome() );       

        if (lojaBanco == null) {
            Map<String, String> response = new HashMap<>();
            response.put("mensagem", "Loja não cadastrada");
            return ResponseEntity.badRequest().body(response); // <-- status 400
        }
      
        return ResponseEntity.ok(lojaBanco);
    }

    @PostMapping(value = "/alterar")
    public ResponseEntity<?> UpLoja(@RequestBody LojaDto lojaDto) {
        Optional<Loja> lojaOptional = lojaRepository.findById(lojaDto.getId());

        if (lojaOptional.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        Loja loja = lojaOptional.get();

        loja.setNome(lojaDto.getNome());
        loja.setCnpj(lojaDto.getCnpj());
        loja.setEmail(lojaDto.getEmail());
        loja.setTelefone(lojaDto.getTelefone());

        Loja lojaAtualizada = lojaRepository.save(loja);

        if (loja != null) {
            Map<String, String> response = new HashMap<>();
            response.put("mensagem", "Loja alterada com sucesso");
            return ResponseEntity.badRequest().body(response); // <-- status 400
        }

        return ResponseEntity.ok(lojaAtualizada);

    }

    @PostMapping(value = "/deletar")
    public ResponseEntity<?> deletar(@RequestBody LojaDto lojaDto) {
       
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println( lojaDto.toString());
        System.out.println("===============================================");
        System.out.println("===============================================");
       
        if (!lojaRepository.existsById(lojaDto.getId())) {
            return ResponseEntity.notFound().build();
        } else {
            lojaRepository.deleteById(lojaDto.getId());
        }

        Map<String, String> response = new HashMap<>();
        response.put("mensagem", "Loja deletada com sucesso");
        return ResponseEntity.badRequest().body(response); // <-- status 400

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


