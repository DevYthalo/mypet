package com.mypet.dto;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;

import com.mypet.modelo.Agenda;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;


public class AgendaDto {

    private Long id;
    
    //@FutureOrPresent(message = "Data deve ser atual ou futura")
    private LocalDate dataDoAgendamento;

    //@FutureOrPresent(message = "Data deve ser atual ou futura")
    private LocalTime hora;

    private boolean disponivel;
    private LojaDto lojaDto;
    private PetDto petDto;
    private Long user;

    @Deprecated
    public AgendaDto() {
    }

     public AgendaDto(
            @NotNull(message = "Campo não pode ser nulo") @FutureOrPresent(message = "Data deve ser atual ou futura") LocalDate dataDoAgendamento,
            @FutureOrPresent(message = "Data deve ser atual ou futura") @NotBlank(message = "O campo é obrigatório") LocalTime hora,
            boolean disponivel, LojaDto lojaDto, PetDto petDto) {
        this.dataDoAgendamento = dataDoAgendamento;
        this.hora = hora;
        this.disponivel = disponivel;
        this.lojaDto = lojaDto;
        this.petDto = petDto;
    }

    public AgendaDto(@FutureOrPresent(message = "Data deve ser atual ou futura") LocalDate dataDoAgendamento,
            @FutureOrPresent(message = "Data deve ser atual ou futura") LocalTime hora, boolean disponivel,
            LojaDto lojaDto, PetDto petDto, Long user) {
        this.dataDoAgendamento = dataDoAgendamento;
        this.hora = hora;
        this.disponivel = disponivel;
        this.lojaDto = lojaDto;
        this.petDto = petDto;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataDoAgendamento() {
        return dataDoAgendamento;
    }

    public void setDataDoAgendamento(LocalDate dataDoAgendamento) {
        this.dataDoAgendamento = dataDoAgendamento;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public LojaDto getLojaDto() {
        return lojaDto;
    }

    public void setLojaDto(LojaDto lojaDto) {
        this.lojaDto = lojaDto;
    }

    public PetDto getPetDto() {
        return petDto;
    }

    public void setPetDto(PetDto petDto) {
        this.petDto = petDto;
    }

     public Agenda novoAgenda() {
         return new Agenda(dataDoAgendamento, hora, disponivel, lojaDto.novaLoja(), petDto.novoPet());
     }

     public LocalTime getHora() {
         return hora;
     }

     public void setHora(LocalTime hora) {
         this.hora = hora;
     }

     public Long getUser() {
         return user;
     }

     public void setUser(Long user) {
         this.user = user;
     }

     @Override
     public String toString() {
        return "AgendaDto [id=" + id + ", dataDoAgendamento=" + dataDoAgendamento + ", hora=" + hora + ", disponivel="
                + disponivel + ", lojaDto=" + lojaDto + ", petDto=" + petDto + ", user=" + user + "]";
     }
}
