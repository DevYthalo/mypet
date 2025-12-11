package com.mypet.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Responsavel;

public interface ResponsavelRepository extends JpaRepository<Responsavel, Long> {
   
    
    @Query (value =  "select * from responsavel where nome like ?", nativeQuery = true)
    public Responsavel findByNome(String nome);

    @Query (value =  "select * from responsavel where email like ?", nativeQuery = true)
    public Responsavel findByEmail(String email);

    
    @Query (value =  "select * from responsavel where senha like ?", nativeQuery = true)
    public Responsavel findBySenha(String senha);


    @Query (value =  "select * from responsavel where id like ?", nativeQuery = true)
    public Responsavel findByChave(Long Id);

    @Query (value = "select * from responsavel where email like ? and senha like ?", nativeQuery = true)
    Optional <Responsavel> findBySenhaEmail(String email, String senha);

}
