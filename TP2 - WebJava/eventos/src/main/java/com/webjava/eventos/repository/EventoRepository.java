package com.webjava.eventos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webjava.eventos.entity.Evento;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {
}