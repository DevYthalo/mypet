package com.mypet.dto;

import com.mypet.modelo.Responsavel;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ResponsavelDto {
   
    private Long id;
    @NotBlank(message = "O nome não pode estar em branco.")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres.")
    @Pattern(
        regexp = "^[A-Za-zÀ-ÖØ-öø-ÿ\\s]+$",
        message = "O nome deve conter apenas letras e espaços (sem números ou símbolos)."
    )
    private String nome;

    // @NotBlank(message = "O email não pode estar em branco.")
    // @Email(message = "O email deve ser válido.")
    // @Size(max = 100, message = "O email deve ter no máximo 100 caracteres.")
    private String email;

    // @NotBlank(message = "O telefone não pode estar em branco.")
    // @Pattern(
    //     regexp = "\\d{10,11}",
    //     message = "O telefone deve conter 10 ou 11 dígitos numéricos."
    // )
    // @Size(max = 15, message = "O telefone deve ter no máximo 15 caracteres.")
    private String telefone;

    // @NotBlank(message = "A senha não pode estar em branco.")
    // @Pattern(
    //     regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{5,}$",
    //     message = "A senha deve conter no mínimo 5 caracteres, incluindo letras maiúsculas, minúsculas e números."
    // )
    @Size(max = 10, message = "A senha deve ter no máximo 10 caracteres.")
    private String senha;
    
    //private EnderecoDto enderecoDto;


    @Deprecated
    public ResponsavelDto() {
    }

    public ResponsavelDto(String nome, String email, String telefone, String senha) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.senha = senha;       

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

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }


    public Responsavel novoResponsavel(){
        return new Responsavel(this.nome, this.email, this.telefone, this.senha);
    }

    public void retiraEspacos() {
        this.nome = this.nome.trim();
        this.email = this.email.trim();
        this.telefone = this.telefone.trim();
        this.senha = this.senha.trim();
    }

    @Override
    public String toString() {
        return "ResponsavelDto [id=" + id + ", nome=" + nome + ", email=" + email + ", telefone=" + telefone
                + ", senha=" + senha + "]";
    }

    

}