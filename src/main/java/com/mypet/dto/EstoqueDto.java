package com.mypet.dto;
import com.mypet.modelo.Estoque;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class EstoqueDto {
    
    private Long id;

    @NotNull(message = "O campo não pode estar vazio")
    @Positive(message = "O valor deve ser positivo")
    private Double valorUnitario;

    @Min(value = 1, message = "Quantidade deve ser pelo menos 1")
    @Positive(message = "O valor deve ser positivo")
    private int quantidade; 

    @Deprecated
    public EstoqueDto() {
    }

    public EstoqueDto(Double valorUnitario, int quantidade) {
        this.valorUnitario = valorUnitario;
        this.quantidade = quantidade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(Double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

   @Override
    public String toString() {
        return "EstoqueDto [id=" + id + ", valorUnitario=" + valorUnitario + ", quantidade=" + quantidade + "]";
    }

   public Estoque novoEstoque(){
    return new Estoque(valorUnitario, quantidade);
   }

    

}
