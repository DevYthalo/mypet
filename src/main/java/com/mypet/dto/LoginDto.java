package com.mypet.dto;

import com.mypet.modelo.Estoque;
import com.mypet.modelo.Login;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginDto {
    
    private Long id;
    private String email;
    private String senha;
    
    @Deprecated
    public LoginDto() {
    }

    public LoginDto(Long id, String email, String senha) {
        this.id = id;
        this.email = email;
        this.senha = senha;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
   
    public Login noovoLogin(){
        return new Login(email, senha);
       }

    @Override
    public String toString() {
        return "LoginDto [id=" + id + ", email=" + email + ", senha=" + senha + "]";
    }    
}
