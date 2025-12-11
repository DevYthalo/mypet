package com.mypet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Remedio;

public interface RemedioRepository extends JpaRepository<Remedio, Long> {

    @Query(value="select * from Remedio where nome_remedio like ?", nativeQuery = true)
    public Remedio findByNomeRemedio(String nomeRemedio);

    
}