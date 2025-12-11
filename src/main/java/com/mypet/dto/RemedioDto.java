package com.mypet.dto;

import com.mypet.modelo.Remedio;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class RemedioDto {
    
    private Long id;

    @NotBlank(message = "O nome do remédio é obrigatório.")
    @Size(min = 3, max = 100, message = "O nome do produto deve ter entre 3 e 100 caracteres.")
    private String nomeRemedio;

    @NotBlank(message = "A descrição é obrigatória.")
    @Size(min = 10, max = 255, message = "A descrição deve ter entre 10 e 255 caracteres.")
    private String descricao;

    @NotNull(message = "O preço é obrigatório.")
    @DecimalMin(value = "0.01", message = "O preço deve ser maior que zero.")
    private Double preco;
   
    @Deprecated
    public RemedioDto() {
    }

    public RemedioDto(String nomeRemedio, String descricao, Double preco) {
        this.nomeRemedio = nomeRemedio;
        this.descricao = descricao;
        this.preco = preco;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeRemedio() {
        return nomeRemedio;
    }

    public void setNomeRemedio(String nomeRemedio) {
        this.nomeRemedio = nomeRemedio;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "RemedioDto [id=" + id + ", nomeRemedio=" + nomeRemedio + ", descricao=" + descricao + ", preco=" + preco
                + "]";
    }

    public Remedio novoRemedio(){
    return new Remedio(nomeRemedio, descricao, preco);
   }
    
}
