package com.mypet.dto;

import com.mypet.modelo.CadastroProduto;

public class CadastroProdutoDto {

    private Long id;
    private String nome;
    private String descricao;
    private String imagem;

    public CadastroProdutoDto(CadastroProduto produto) {
        this.id = produto.getId();
        this.nome = produto.getNome();
        this.descricao = produto.getDescricao();
        this.imagem = produto.getImagem();
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getImagem() {
        return imagem;
    }
}
