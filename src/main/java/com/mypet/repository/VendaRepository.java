package com.mypet.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Responsavel;
import com.mypet.modelo.Venda;

public interface VendaRepository extends JpaRepository<Venda, Long> {
    List<Venda> findByLoja(String loja);
    Optional<Venda> findByLojaAndDataCompra(String loja, String dataCompra);
}
