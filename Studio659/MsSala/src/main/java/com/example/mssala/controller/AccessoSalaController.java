package com.example.mssala.controller;

import com.example.mssala.entity.AccessoSala;
import com.example.mssala.repository.AccessoSalaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accessi")
@CrossOrigin(origins = "http://localhost:5173")
public class AccessoSalaController {

    private final AccessoSalaRepository accessoSalaRepository;

    public AccessoSalaController(AccessoSalaRepository accessoSalaRepository) {
        this.accessoSalaRepository = accessoSalaRepository;
    }

    @GetMapping // http://localhost:8082/accessi
    public List<AccessoSala> getTutti() {
        return accessoSalaRepository.findAll();
    }

    @GetMapping("/sala/{salaId}")
    public List<AccessoSala> getPerSala(@PathVariable Long salaId) {
        return accessoSalaRepository.findByIdSalaId(salaId);
    }
}