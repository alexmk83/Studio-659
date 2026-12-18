package com.example.msprenotazione.repository;

import com.example.msprenotazione.entity.Prenotazione;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// Estendendo JpaRepository eredita metodi già pronti come findAll(), findById(), save(), deleteById()...
public interface PrenotazioneRepository extends JpaRepository<Prenotazione, Long> {

    List<Prenotazione> findByUtenteId(Long utenteId);

    List<Prenotazione> findBySalaId(Long salaId);

    List<Prenotazione> findByStato(String stato);
}