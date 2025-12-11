package com.mypet.modelo;

import java.io.Serializable;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Agenda implements Serializable {

    private static final Long Serializable = 1L;

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dataDoAgendamento;
    private LocalTime Hora;
    private boolean disponivel;
     
    @ManyToOne
    @JoinColumn(name = "fk_loja")
    private Loja loja;

    @ManyToOne
    @JoinColumn(name = "fk_pet")
    private Pet pet;
    
    @Deprecated
    public Agenda() {
    }

    public Agenda(LocalDate dataDoAgendamento, LocalTime hora, boolean disponivel, Loja loja,
            Pet pet) {
        this.dataDoAgendamento = dataDoAgendamento;
        Hora = hora;
        this.disponivel = disponivel;
        this.loja = loja;
        this.pet = pet;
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

    public Loja getLoja() {
        return loja;
    }

    public void setLoja(Loja loja) {
        this.loja = loja;
    }

    public Pet getPet() {
        return pet;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }


    public LocalTime getHora() {
        return Hora;
    }
    
    public void setHora(LocalTime hora) {
        Hora = hora;
    }

    @Override
    public String toString() {
        return "Agenda [id=" + id + ", dataDoAgendamento=" + dataDoAgendamento + ", Hora=" + Hora + ", disponivel="
                + disponivel + ", loja=" + loja + ", pet=" + pet + "]";
    } 
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((dataDoAgendamento == null) ? 0 : dataDoAgendamento.hashCode());
        result = prime * result + ((Hora == null) ? 0 : Hora.hashCode());
        result = prime * result + (disponivel ? 1231 : 1237);
        result = prime * result + ((loja == null) ? 0 : loja.hashCode());
        result = prime * result + ((pet == null) ? 0 : pet.hashCode());
        return result;
    }
    
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
        return true;
        if (obj == null)
        return false;
        if (getClass() != obj.getClass())
        return false;
        Agenda other = (Agenda) obj;
        if (id == null) {
            if (other.id != null)
            return false;
        } else if (!id.equals(other.id))
        return false;
        if (dataDoAgendamento == null) {
            if (other.dataDoAgendamento != null)
                return false;
        } else if (!dataDoAgendamento.equals(other.dataDoAgendamento))
        return false;
        if (Hora == null) {
            if (other.Hora != null)
            return false;
        } else if (!Hora.equals(other.Hora))
        return false;
        if (disponivel != other.disponivel)
        return false;
        if (loja == null) {
            if (other.loja != null)
            return false;
        } else if (!loja.equals(other.loja))
        return false;
        if (pet == null) {
            if (other.pet != null)
            return false;
        } else if (!pet.equals(other.pet))
        return false;
        return true;
    }
    
    
}