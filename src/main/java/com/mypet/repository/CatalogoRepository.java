package com.mypet.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mypet.modelo.Catalogo;

public interface CatalogoRepository extends JpaRepository<Catalogo, Long> {

    // Pesquisa por item ignorando maiúsculas/minúsculas usando JPQL
    @Query("SELECT c FROM Catalogo c WHERE LOWER(c.item) LIKE LOWER(CONCAT('%', :item, '%'))")
    List<Catalogo> findByItemContainingIgnoreCase(@Param("item") String item);

    // Pesquisa por disponibilidade
    @Query("SELECT c FROM Catalogo c WHERE c.disponivel = :disponivel")
    List<Catalogo> findByDisponivel(@Param("disponivel") boolean disponivel);
}

