package com.mypet.controller;

import java.net.URI;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

import com.mypet.dto.AgendaDto;
import com.mypet.dto.EnderecoDto;
import com.mypet.modelo.Agenda;
import com.mypet.modelo.Endereco;
import com.mypet.modelo.Loja;
import com.mypet.modelo.Pet;
import com.mypet.repository.AgendaRepository;
import com.mypet.repository.LojaRepository;
import com.mypet.repository.PetRespository;

import jakarta.validation.Valid;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "/agenda")
public class AgendaController {

    @Autowired
    private AgendaRepository agendaRepository;

    @Autowired
    private LojaRepository lojaRepository;

    @Autowired
    private PetRespository petRespository;

    @GetMapping(value = "/imprimir/id")
    public void imprimir() {
        System.out.println("chamou o metodo imprimir");
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        agendaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/insertagenda")
    public ResponseEntity<?> insertAgenda(@Valid @RequestBody AgendaDto agendaDto) {

        if (agendaDto.getUser() == 0) {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "usuário não logado");
            return ResponseEntity.ok(response);
        }

        // Verifica se a loja existe ou cria uma nova
        Loja loja = lojaRepository.findById(agendaDto.getLojaDto().getId())
                .orElseGet(() -> lojaRepository.save(agendaDto.getLojaDto().novaLoja()));

        // Verifica se o pet existe ou cria um novo
        Pet pet = petRespository.findById(agendaDto.getPetDto().getId())
                .orElseGet(() -> petRespository.save(agendaDto.getPetDto().novoPet()));

        // Verifica se já existe uma agenda com o mesmo horário
        return Optional.ofNullable(agendaRepository.findByHorainicio(agendaDto.getHora()))
                .map(existingAgenda -> ResponseEntity.status(HttpStatus.CONFLICT).body(existingAgenda))
                .orElseGet(() -> {
                    Agenda agendaNova = agendaDto.novoAgenda();
                    agendaNova.setLoja(loja);
                    agendaNova.setPet(pet);

                    Agenda agendaSalva = agendaRepository.save(agendaNova);

                    URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                            .path("/{id}")
                            .buildAndExpand(agendaSalva.getId())
                            .toUri();

                    return ResponseEntity.created(uri).body(agendaSalva);
                });
    }

    // LISTAR TODOS
    @GetMapping(value = "/listar")
    public List<Agenda> findAll() {
        return agendaRepository.findAll();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Agenda> buscarPorId(@PathVariable Long id) {
        Optional<Agenda> agenda = agendaRepository.findById(id);
        return agenda.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // BUSCAR AGENDAS DISPONÍVEIS
    @GetMapping("/buscaragendasdisponiveis")
    public List<Agenda> buscarAgendasDisponiveis() {
        return agendaRepository.findByDisponivel(true);
    }

    // BUSCAR AGENDAS NÃO DISPONÍVEIS
    @GetMapping("/buscaragendasnaodisponiveis")
    public List<Agenda> buscarAgendasNaoDisponiveis() {
        return agendaRepository.findByDisponivel(false);
    }

    // CONSULTAR POR HORA DE INÍCIO
    @GetMapping(value = "/consultarporHorainicio/{horainicio}")
    public ResponseEntity<Agenda> consultarPorHoraInicio(@PathVariable LocalTime horainicio) {
        try {
            Agenda agenda = agendaRepository.findByHorainicio(horainicio);
            if (agenda == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(agenda);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

  @PutMapping(value = "/UpAgenda/{id}")
  public ResponseEntity<Agenda> upAgenda(@PathVariable long id, @RequestBody AgendaDto agendaDto) {

    System.out.println("-----------------------------------------------------------------------");
    System.out.println(agendaDto.toString());
    System.out.println("-----------------------------------------------------------------------");



      Optional<Agenda> agendaExistente = agendaRepository.findById(id);

      if (agendaExistente.isEmpty()) {
          return ResponseEntity.notFound().build();
      }
      
      Agenda agenda = agendaExistente.get();
      agenda.setDataDoAgendamento(agendaDto.getDataDoAgendamento());
      agenda.setHora(agendaDto.getHora());
    //   agenda.setPet(agendaDto.getPetDto().getClass());
    //   agenda.setLoja(agendaDto.getLojaDto().getId());

      Agenda agendaAtualizado = agendaRepository.save(agenda);

      return ResponseEntity.ok(agendaAtualizado);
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
