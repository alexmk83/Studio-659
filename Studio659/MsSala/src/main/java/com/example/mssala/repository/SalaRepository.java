package com.example.mssala.repository;
import com.example.mssala.entity.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// estendendo JpaRepository eredita metodi già pronti come findAll(), findById() etc...
public interface SalaRepository extends JpaRepository<Sala, Long> {
    List<Sala> findBySede(String sede);

    List<Sala> findByAttivaTrue();

    List<Sala> findByRegistrazioneDisponibileTrue();
}
