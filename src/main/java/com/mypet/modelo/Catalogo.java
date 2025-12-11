package com.mypet.modelo;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
// import jakarta.validation.constraints.NotBlank;
// import jakarta.validation.constraints.Size;

@Entity
public class Catalogo implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    // @NotBlank(message = "O nome do item é obrigatório")
    // @Size(min = 3, max = 100, message = "O nome do item deve ter entre 3 e 100 caracteres")
    private String item;

    private boolean disponivel;

    public Catalogo() {}

    public Catalogo(String item, boolean disponivel) {
        this.item = item;
        this.disponivel = disponivel;
    }

    // Getters e Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}
