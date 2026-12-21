package com.example.mstrasporto.repository;

import com.example.mstrasporto.entity.Consegna;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConsegnaRepository extends JpaRepository<Consegna, Long> {

    List<Consegna> findByStato(String stato);

    List<Consegna> findByPrenotazioneId(Long prenotazioneId);
}
