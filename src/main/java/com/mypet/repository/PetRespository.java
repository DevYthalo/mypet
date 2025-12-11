
package com.mypet.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Pet;

public interface PetRespository extends JpaRepository<Pet, Long> {

    @Query(value = "select * from Pet where responsavel like ?", nativeQuery = true)
    public Pet findByResponsavel(String responsavel); 

    @Query(value = "select * from Pet where nome like ?", nativeQuery = true) 
    public Pet findBynomePet(String nomePet); 

    @Query(value = "select * from Pet where nome like ? and raca like ?;", nativeQuery = true) 
    public Pet findByBuscarPet(String nomePet, String raca); 

    @Query(value = "select * from Pet where fk_responsavel like ?", nativeQuery = true)                                                                                
    public List<Pet> findByUser(Long user);

    @Query(value = "select * from pet where nome = ? and fk_responsavel = ?", nativeQuery = true) 
    public Pet findByNomeAndResponsavel(String nome, Long idResponsavel); 


}