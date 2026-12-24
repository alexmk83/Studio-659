package com.example.mssala.repository;

import com.example.mssala.entity.AccessoSala;
import com.example.mssala.entity.AccessoSalaId;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AccessoSalaRepository extends JpaRepository<AccessoSala, AccessoSalaId> {
    List<AccessoSala> findByIdSalaId(Long salaId);
}