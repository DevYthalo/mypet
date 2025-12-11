package com.mypet.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EsteticaDto {

    private Long id;

    @NotBlank(message = "O nome do serviço é obrigatório.")
    @Size(min = 3, max = 100, message = "O nome do serviço deve ter entre 3 e 100 caracteres.")
    private String nomeServico;

    @NotBlank(message = "A descrição é obrigatória.")
    @Size(min = 10, max = 255, message = "A descrição deve ter entre 10 e 255 caracteres.")
    private String descricao;

    @Deprecated
    public EsteticaDto() {
    }

    public EsteticaDto(String nomeServico, String descricao) {
        this.nomeServico = nomeServico;
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeServico() {
        return nomeServico;
    }

    public void setNomeServico(String nomeServico) {
        this.nomeServico = nomeServico;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

}
