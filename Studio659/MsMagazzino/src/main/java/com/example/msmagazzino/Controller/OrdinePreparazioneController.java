package com.example.msmagazzino.Controller;

import com.example.msmagazzino.entity.OrdinePreparazione;
import com.example.msmagazzino.repository.OrdinePreparazioneRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ordini")
@CrossOrigin(origins = "http://localhost:5173")
public class OrdinePreparazioneController {

    private final OrdinePreparazioneRepository ordineRepository;

    public OrdinePreparazioneController(OrdinePreparazioneRepository ordineRepository) {
        this.ordineRepository = ordineRepository;
    }

    // Vedi tutti gli ordini salvati nel DB: GET http://localhost:8084/ordini
    @GetMapping
    public List<OrdinePreparazione> getTuttiGliOrdini() {
        return ordineRepository.findAll();
    }

    // Filtra per stato: GET http://localhost:8084/ordini/stato/DA_PREPARARE
    @GetMapping("/stato/{stato}")
    public List<OrdinePreparazione> getOrdiniPerStato(@PathVariable String stato) {
        return ordineRepository.findByStato(stato);
    }

    // Aggiorna lo stato: PATCH http://localhost:8084/ordini/1/stato?nuovoStato=IN_PREPARAZIONE
    @PatchMapping("/{id}/stato")
    public ResponseEntity<OrdinePreparazione> aggiornaStato(
            @PathVariable Long id,
            @RequestParam String nuovoStato) {

        return ordineRepository.findById(id).map(ordine -> {
            ordine.setStato(nuovoStato);
            return ResponseEntity.ok(ordineRepository.save(ordine));
        }).orElse(ResponseEntity.notFound().build());
    }
}