package com.mypet.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Endereco;

public interface EnderecoRepository extends JpaRepository<Endereco, Long> {

    @Query(value ="select * from endereco where rua = ? and bairro = ? and numero = ?", nativeQuery = true) 
    public Endereco findByEndereco(String rua, String bairro, String numero); 

    @Query(value ="select * from endereco where id = ?", nativeQuery = true) 
    public Endereco findByEndId(Long id); 

    @Query(value ="select * from endereco where rua = ? and bairro = ? and cidade = ?", nativeQuery = true) 
    public Endereco findByRuaBairrpCidade(String rua, String bairro, String cidade); 

    @Query(value ="select * from endereco where rua = ? and bairro = ? and numero = ?", nativeQuery = true) 
    public Optional <Endereco> findByEnd(String rua, String bairro, String numero); 

     // Busca por rua
     @Query(value = "select * from endereco where rua = ?", nativeQuery = true)
     public Optional<Endereco> findByRua(String rua);
 
     // Busca por bairro
     @Query(value = "select * from endereco where bairro = ?", nativeQuery = true)
     public Optional<Endereco> findByBairro(String bairro);
 
     // Busca por cidade
     @Query(value = "select * from endereco where cidade = ?", nativeQuery = true)
     public Optional<Endereco> findByCidade(String cidade);
}

    

