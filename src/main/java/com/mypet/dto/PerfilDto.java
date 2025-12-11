package com.mypet.dto;

import java.util.Arrays;

import com.mypet.modelo.Perfil;

public class PerfilDto {
    private long id;
    private byte[] perfil;
    private String fotoUrl;
    private Long user;

        // o spring boot le pela ordem favor nao alterar a ordem em que se encontra o id
    @Deprecated
    public PerfilDto() {
    }

    public PerfilDto(byte[] perfil, long id, String fotoUrl) {
        this.perfil = perfil;
        this.id = id;
        this.fotoUrl = fotoUrl;
    }

    public PerfilDto(long id, byte[] perfil, String fotoUrl, Long user) {
        this.id = id;
        this.perfil = perfil;
        this.fotoUrl = fotoUrl;
        this.user = user;
    }

    public byte[] getPerfil() {
        return perfil;
    }

    public void setPerfil(byte[] perfil) {
        this.perfil = perfil;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFotoUrl() {
        return fotoUrl;
    }

    public void setFotoUrl(String fotoUrl) {
        this.fotoUrl = fotoUrl;
    }

    

    @Override
    public String toString() {
        return "PerfilDto [id=" + id + ", perfil=" + Arrays.toString(perfil) + ", fotoUrl=" + fotoUrl + ", user=" + user
                + "]";
    }

    public Perfil novoPerfil() {
        return new Perfil(this.perfil, this.id, this.fotoUrl);
    }

    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

   

}