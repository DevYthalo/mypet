package com.mypet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Estetica;

public interface EsteticaRepository extends JpaRepository<Estetica, Long> {
    // Estetica findByNome(String nomeServico);

        @Query(value = "select * from Estetica where nome like ?", nativeQuery = true) // Consulta nativa para buscar                                                                                      // Pet por bairro
    public Estetica findByNome(String nomeProduto);
}

