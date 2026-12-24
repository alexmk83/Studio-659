package com.example.msmagazzino.Controller;

import com.example.msmagazzino.config.RabbitConfigMagazzino;
import com.example.msmagazzino.entity.OrdinePreparazione;
import com.example.msmagazzino.repository.OrdinePreparazioneRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ordini")
@CrossOrigin(origins = "http://localhost:5173")
public class OrdinePreparazioneController {

    private final OrdinePreparazioneRepository ordineRepository;
    private final RabbitTemplate rabbitTemplate;

    public OrdinePreparazioneController(OrdinePreparazioneRepository ordineRepository, RabbitTemplate rabbitTemplate) {
        this.ordineRepository = ordineRepository;
        this.rabbitTemplate = rabbitTemplate;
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
            OrdinePreparazione salvato = ordineRepository.save(ordine);

            if ("PRONTA".equalsIgnoreCase(nuovoStato)) {
                rabbitTemplate.convertAndSend(
                        RabbitConfigMagazzino.EXCHANGE,
                        RabbitConfigMagazzino.ROUTING_KEY_KIT_PRONTO,
                        salvato
                );
            }
            return ResponseEntity.ok(salvato);
        }).orElse(ResponseEntity.notFound().build());
    }
}