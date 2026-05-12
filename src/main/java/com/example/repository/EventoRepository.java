package com.example.repository;

import com.example.entity.Evento;
import com.example.enums.CategoriaEvento;
import com.example.enums.StatusEvento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, Long> {

    List<Evento> findByStatus(StatusEvento status);

    List<Evento> findByCategoria(CategoriaEvento categoria);

    List<Evento> findByOrganizadorContainingIgnoreCase(String organizador);

    List<Evento> findByStatusOrderByDataEventoAsc(StatusEvento status);

}