package com.example.mstrasporto.controller;

import com.example.mstrasporto.entity.Consegna;
import com.example.mstrasporto.repository.ConsegnaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/consegne")
@CrossOrigin(origins = "http://localhost:5173")
public class ConsegnaController {

    private final ConsegnaRepository consegnaRepository;

    public ConsegnaController(ConsegnaRepository consegnaRepository) {
        this.consegnaRepository = consegnaRepository;
    }

    // 1. Tutte le consegne: GET http://localhost:8085/consegne
    @GetMapping
    public List<Consegna> getTutteLeConsegne() {
        return consegnaRepository.findAll();
    }

    // 2. Filtra per stato (es. DA_PARTIRE): GET http://localhost:8085/consegne/stato/DA_PARTIRE
    @GetMapping("/stato/{stato}")
    public List<Consegna> getConsegnePerStato(@PathVariable String stato) {
        return consegnaRepository.findByStato(stato);
    }

    // 3. Crea una nuova consegna: POST http://localhost:8085/consegne
    @PostMapping
    public ResponseEntity<Consegna> creaConsegna(@RequestBody Consegna nuovaConsegna) {
        if (nuovaConsegna.getStato() == null || nuovaConsegna.getStato().isBlank()) {
            nuovaConsegna.setStato("DA_PARTIRE");
        }
        Consegna salvata = consegnaRepository.save(nuovaConsegna);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvata);
    }

    // 4. Aggiorna stato: PATCH http://localhost:8085/consegne/1/stato?nuovoStato=CONSEGNATA
    @PatchMapping("/{id}/stato")
    public ResponseEntity<Consegna> aggiornaStato(
            @PathVariable Long id,
            @RequestParam String nuovoStato) {

        return consegnaRepository.findById(id).map(consegna -> {
            consegna.setStato(nuovoStato);
            if ("CONSEGNATA".equalsIgnoreCase(nuovoStato)) {
                consegna.setOrarioConsegna(LocalDateTime.now());
            }
            return ResponseEntity.ok(consegnaRepository.save(consegna));
        }).orElse(ResponseEntity.notFound().build());
    }
}