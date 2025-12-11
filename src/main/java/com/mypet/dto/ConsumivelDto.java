package com.mypet.dto;

import com.mypet.modelo.Consumivel;

public class ConsumivelDto {
    
    private Long id;
    private String nomeProduto;
    private String descricao;
    private Double preco;

    @Deprecated
    public ConsumivelDto() {
    }

    public ConsumivelDto(String nomeProduto, String descricao, Double preco) {
        this.nomeProduto = nomeProduto;
        this.descricao = descricao;
        this.preco = preco;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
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
        return "ConsumivelDto [id=" + id + ", nomeProduto=" + nomeProduto + ", descricao=" + descricao + ", preco="
                + preco + "]";
    }

        public Consumivel novoConsumivel(){
    return new Consumivel(nomeProduto, descricao, preco);
   }
}