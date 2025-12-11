package com.mypet.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import com.mypet.modelo.Catalogo;

public class CatalogoDto {

    @NotBlank(message = "O nome do item é obrigatório")
    @Size(min = 3, max = 100, message = "O nome do item deve ter entre 3 e 100 caracteres")
    private String item;

    @NotNull(message = "A disponibilidade deve ser informada (true ou false)")
    private Boolean disponivel;

    // Getters e Setters
    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public Boolean getDisponivel() {
        return disponivel;
    }

    public void setDisponivel(Boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return "CatalogoDto [item=" + item + ", disponivel=" + disponivel + "]";
    }

    // Converter DTO em entidade
    public Catalogo toCatalogo() {
        return new Catalogo(item, disponivel);
    }
}
