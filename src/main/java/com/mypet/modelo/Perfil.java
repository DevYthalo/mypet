package com.mypet.modelo;

import java.util.Arrays;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Perfil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private byte[] perfil;
    private String fotoUrl;

         // o spring boot le pela ordem favor nao alterar a ordem em que se encontra o id
    public Perfil() {
    }

    public Perfil(byte[] perfil, Long id, String fotoUrl) {
        this.perfil = perfil;
        this.id = id;
        this.fotoUrl = fotoUrl;
    }

    public byte[] getPerfil() {
        return perfil;
    }

    public void setPerfil(byte[] perfil) {
        this.perfil = perfil;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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
        return "Perfil [perfil=" + Arrays.toString(perfil) + ", id=" + id + ", fotoUrl=" + fotoUrl + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + Arrays.hashCode(perfil);
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((fotoUrl == null) ? 0 : fotoUrl.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Perfil other = (Perfil) obj;
        if (!Arrays.equals(perfil, other.perfil))
            return false;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        if (fotoUrl == null) {
            if (other.fotoUrl != null)
                return false;
        } else if (!fotoUrl.equals(other.fotoUrl))
            return false;
        return true;
    }


}
