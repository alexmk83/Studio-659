package com.example.msprenotazione.controller;

import com.example.msprenotazione.entity.Prenotazione;
import com.example.msprenotazione.repository.PrenotazioneRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prenotazioni")
@CrossOrigin(origins = "http://localhost:5173") // Porta tipica di React con Vite
public class PrenotazioneController {

    private final PrenotazioneRepository prenotazioneRepository;

    // Constructor injection
    public PrenotazioneController(PrenotazioneRepository prenotazioneRepository) {
        this.prenotazioneRepository = prenotazioneRepository;
    }

    // Leggi tutte le prenotazioni: GET http://localhost:8083/prenotazioni
    @GetMapping
    public List<Prenotazione> getTutteLePrenotazioni() {
        return prenotazioneRepository.findAll();
    }

    // Leggi una singola prenotazione per ID: GET http://localhost:8083/prenotazioni/1
    @GetMapping("/{id}")
    public ResponseEntity<Prenotazione> getPrenotazioneById(@PathVariable Long id) {
        return prenotazioneRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Leggi tutte le prenotazioni di un utente: GET http://localhost:8083/prenotazioni/utente/1
    @GetMapping("/utente/{utenteId}")
    public List<Prenotazione> getPrenotazioniByUtente(@PathVariable Long utenteId) {
        return prenotazioneRepository.findByUtenteId(utenteId);
    }

    // Leggi tutte le prenotazioni di una sala: GET http://localhost:8083/prenotazioni/sala/1
    @GetMapping("/sala/{salaId}")
    public List<Prenotazione> getPrenotazioniBySala(@PathVariable Long salaId) {
        return prenotazioneRepository.findBySalaId(salaId);
    }

    // Crea una nuova prenotazione: POST http://localhost:8083/prenotazioni
    @PostMapping
    public ResponseEntity<Prenotazione> creaPrenotazione(@RequestBody Prenotazione nuovaPrenotazione) {
        Prenotazione salvata = prenotazioneRepository.save(nuovaPrenotazione);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvata);
    }

    // Elimina una prenotazione: DELETE http://localhost:8083/prenotazioni/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminaPrenotazione(@PathVariable Long id) {
        if (!prenotazioneRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        prenotazioneRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Ottieni gli ID degli strumenti di una prenotazione: GET http://localhost:8083/prenotazioni/1/strumenti
    @GetMapping("/{id}/strumenti")
    public ResponseEntity<List<Long>> getStrumentiByPrenotazione(@PathVariable Long id) {
        return prenotazioneRepository.findById(id)
                .map(prenotazione -> ResponseEntity.ok(prenotazione.getStrumentiIds()))
                .orElse(ResponseEntity.notFound().build());
    }
}