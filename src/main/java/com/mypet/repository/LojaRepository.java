package com.mypet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Loja;

public interface LojaRepository extends JpaRepository<Loja, Long> {

    @Query(value="select * from Loja where nome like ?", nativeQuery = true)
    public Loja findByNome(String nome);

    @Query(value ="select * from Loja where nome like ? and cnpj like ?", nativeQuery = true)
    public Loja findByNomeAndCpf(String nome, String cnpj);
}