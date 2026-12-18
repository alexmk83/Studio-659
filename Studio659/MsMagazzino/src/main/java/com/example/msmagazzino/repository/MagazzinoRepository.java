package com.example.msmagazzino.repository;

import com.example.msmagazzino.entity.Strumento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MagazzinoRepository extends JpaRepository<Strumento, Long> {

    // Tutti gli strumenti con disponibile = true
    List<Strumento> findByDisponibileTrue();

    // Filtra per categoria (es. "Chitarra", "Tastiera", "Microfono")
    List<Strumento> findByCategoria(String categoria);

}