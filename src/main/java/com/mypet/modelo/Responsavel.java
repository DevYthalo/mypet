package com.mypet.modelo;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Responsavel implements Serializable {

    private static final long serialVersionUID   = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String senha;
    
    // @ManyToOne
    // @JoinColumn(name = "fk_endereco")
    // private Endereco endereco;
    

    @Deprecated
    public Responsavel() {
    }


    public Responsavel(String nome, String email, String telefone, String senha) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.senha = senha;
    }

    //    public Responsavel(String nome, String email, String telefone, String senha, Endereco endereco) {
    //     this.nome = nome;
    //     this.email = email;
    //     this.telefone = telefone;
    //     this.senha = senha;
    //     this.endereco = endereco;
    // }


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


    // public Endereco getEndereco() {
    //     return endereco;
    // }


    // public void setEndereco(Endereco endereco) {
    //     this.endereco = endereco;
    // }


    // @Override
    // public String toString() {
    //     return "Responsavel [id=" + id + ", nome=" + nome + ", email=" + email + ", telefone=" + telefone + ", senha="
    //             + senha + ", endereco=" + endereco + "]";
    // }
    

    // @Override
    // public int hashCode() {
    //     final int prime = 31;
    //     int result = 1;
    //     result = prime * result + ((id == null) ? 0 : id.hashCode());
    //     result = prime * result + ((nome == null) ? 0 : nome.hashCode());
    //     result = prime * result + ((email == null) ? 0 : email.hashCode());
    //     result = prime * result + ((telefone == null) ? 0 : telefone.hashCode());
    //     result = prime * result + ((senha == null) ? 0 : senha.hashCode());
    //     result = prime * result + ((endereco == null) ? 0 : endereco.hashCode());
    //     return result;
    // }


    // @Override
    // public boolean equals(Object obj) {
    //     if (this == obj)
    //         return true;
    //     if (obj == null)
    //         return false;
    //     if (getClass() != obj.getClass())
    //         return false;
    //     Responsavel other = (Responsavel) obj;
    //     if (id == null) {
    //         if (other.id != null)
    //             return false;
    //     } else if (!id.equals(other.id))
    //         return false;
    //     if (nome == null) {
    //         if (other.nome != null)
    //             return false;
    //     } else if (!nome.equals(other.nome))
    //         return false;
    //     if (email == null) {
    //         if (other.email != null)
    //             return false;
    //     } else if (!email.equals(other.email))
    //         return false;
    //     if (telefone == null) {
    //         if (other.telefone != null)
    //             return false;
    //     } else if (!telefone.equals(other.telefone))
    //         return false;
    //     if (senha == null) {
    //         if (other.senha != null)
    //             return false;
    //     } else if (!senha.equals(other.senha))
    //         return false;
    //     if (endereco == null) {
    //         if (other.endereco != null)
    //             return false;
    //     } else if (!endereco.equals(other.endereco))
    //         return false;
    //     return true;
    // }

    @Override
    public String toString() {
        return "Responsavel [id=" + id + ", nome=" + nome + ", email=" + email + ", telefone=" + telefone + ", senha="
                + senha + "]";
    }


    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((nome == null) ? 0 : nome.hashCode());
        result = prime * result + ((email == null) ? 0 : email.hashCode());
        result = prime * result + ((telefone == null) ? 0 : telefone.hashCode());
        result = prime * result + ((senha == null) ? 0 : senha.hashCode());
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
        Responsavel other = (Responsavel) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        if (nome == null) {
            if (other.nome != null)
                return false;
        } else if (!nome.equals(other.nome))
            return false;
        if (email == null) {
            if (other.email != null)
                return false;
        } else if (!email.equals(other.email))
            return false;
        if (telefone == null) {
            if (other.telefone != null)
                return false;
        } else if (!telefone.equals(other.telefone))
            return false;
        if (senha == null) {
            if (other.senha != null)
                return false;
        } else if (!senha.equals(other.senha))
            return false;
        return true;
    }



    // public Endereco getEndereco() {
    //     return endereco;
    // }


    // public void setEndereco(Endereco endereco) {
    //     this.endereco = endereco;
    // }


    
 

    


    
}
