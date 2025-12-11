package com.mypet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.mypet.modelo.CadastroProduto;

@Repository
public interface CadastroProdutoRepository extends JpaRepository<CadastroProduto, Long> {
}
