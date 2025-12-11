package com.mypet.repository;

import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Agenda;

public interface AgendaRepository extends JpaRepository<Agenda, Long> {

    @Query(value = "SELECT * FROM agenda WHERE data_do_agendamento LIKE ?", nativeQuery = true)
    Agenda findByHorainicio(LocalTime horainicio);

    List<Agenda> findByDisponivel(boolean disponivel);
}
