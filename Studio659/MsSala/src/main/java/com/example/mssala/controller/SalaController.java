package com.example.mssala.controller;
import com.example.mssala.entity.Sala;
import com.example.mssala.repository.SalaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sale")
@CrossOrigin(origins = "http://localhost:5173") // Porta tipica di React con Vite (o 3000)
public class SalaController {

    private final SalaRepository salaRepository;

    // Constructor injection: Spring ci passa in automatico l'istanza di SalaRepository
    public SalaController(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    // Leggi tutte le sale: GET http://localhost:8082/sale
    @GetMapping
    public List<Sala> getTutteLeSale() {
        return salaRepository.findAll();
    }

    // Leggi una singola sala per ID: GET http://localhost:8082/sale/1
    @GetMapping("/{id}")
    public ResponseEntity<Sala> getSalaById(@PathVariable Long id) {
        return salaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Tova tutte le sale disponibili: GET http://localhost:8082/sale/disponibili
    @GetMapping("/disponibili")
    public List<Sala> getSaleDisponibili(){
        return salaRepository.findByAttivaTrue();
    }

    // Crea una nuova sala: POST http://localhost:8082/sale
    @PostMapping
    public ResponseEntity<Sala> creaSala(@RequestBody Sala nuovaSala) {
        Sala salvata = salaRepository.save(nuovaSala);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvata);
    }

    // Elimina una sala: DELETE http://localhost:8082/sale/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminaSala(@PathVariable Long id) {
        if (!salaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        salaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
