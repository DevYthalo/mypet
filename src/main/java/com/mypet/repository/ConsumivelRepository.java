package com.mypet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Consumivel;

public interface ConsumivelRepository extends JpaRepository<Consumivel, Long>{
    
        @Query(value = "select * from Consumivel where nome_produto like ?", nativeQuery = true) // Consulta nativa para buscar                                                                                      // Pet por bairro
    public Consumivel findByNome(String nomeProduto);
}
