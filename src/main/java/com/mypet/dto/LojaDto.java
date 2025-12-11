package com.mypet.dto;

import com.mypet.modelo.Loja;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class LojaDto {

    private Long id;

    @NotBlank(message = "O campo não pode estar vazio")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres")
    private String nome;

    @Email(message = "Use um formato de email válido")
    @NotBlank(message = "O campo não pode estar vazio")
    private String email;
    
    @Pattern(regexp = "^\\(\\d{2}\\)\\d{5}-\\d{4}$", message = "Formato de telefone inválido.")
    @NotBlank(message = "O campo não pode estar vazio")
    private String telefone; //Formato de telefone (45)99999-9999

    @NotBlank(message = "CNPJ é obrigatório")
    @Pattern(regexp = "^\\d{2}\\.\\d{3}\\.\\d{3}/\\d{4}-\\d{2}$", message = "Formato do CNPJ inválido. Use 00.000.000/0000-00")
    private String cnpj;
  

    @Deprecated
    public LojaDto() {
    }

    public LojaDto(String nome, String email, String telefone, String cnpj) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cnpj = cnpj;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCpf(String cnpj) {
        this.cnpj = cnpj;
    }

    public Loja novaLoja(){
        return new Loja(this.nome, this.email, this.telefone, this.cnpj);
    }

    @Override
    public String toString() {
        return "LojaDto [id=" + id + ", nome=" + nome + ", email=" + email + ", telefone=" + telefone + ", cnpj=" + cnpj
                + "]";
    }
       
}