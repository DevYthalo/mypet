package com.mypet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Estoque;

public interface EstoqueRepository extends JpaRepository<Estoque, Long> {

    @Query(value="select * from Estoque where quantidade like ?", nativeQuery = true)
    public Estoque findByQuantidade(int quantidade);
}