package com.mypet.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {

    @Query(value = "select * from Login where email = ?1 and passowrd = ?2", nativeQuery = true)
    public Login findByEmailAndPassowrd(String email, String passowrd);
    
    @Query(value = "SELECT * FROM Login WHERE email = ?", nativeQuery = true)
    List<Login> findByEmail(String email);  
    
    @Query(value = "SELECT * FROM Login WHERE email = ?", nativeQuery = true)
    Optional <Login> findByOEmail(String email);

    @Query(value = "SELECT * FROM Login WHERE passowrd = ?", nativeQuery = true)
    List <Login> findByPassowrd(String passowrd);
} 

