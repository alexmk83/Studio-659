package com.example.msmagazzino.repository;

import com.example.msmagazzino.entity.OrdinePreparazione;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrdinePreparazioneRepository extends JpaRepository<OrdinePreparazione, Long> {
    List<OrdinePreparazione> findByStato(String stato);
}