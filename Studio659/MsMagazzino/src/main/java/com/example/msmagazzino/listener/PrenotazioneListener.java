package com.example.msmagazzino.listener;
import com.example.msmagazzino.config.RabbitConfigMagazzino;
import com.example.msmagazzino.entity.OrdinePreparazione;
import com.example.msmagazzino.repository.OrdinePreparazioneRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Map;

@Component
public class PrenotazioneListener {

    private final OrdinePreparazioneRepository ordineRepository;

    public PrenotazioneListener(OrdinePreparazioneRepository ordineRepository) {
        this.ordineRepository = ordineRepository;
    }

    // 1. bisogna gestire gli errori come ha fatto la prof con un error handler molto basic.
    // 2. al posto di fare un Map<String, Object> si potrebbe creare una classe DTO solo con gli attributi
    // che servono, così evitiamo i cast (forse la prof aveva fatto una roba del genere)
    @RabbitListener(queues = RabbitConfigMagazzino.QUEUE_PRENOTAZIONE_CONFERMATA)
    public void onPrenotazioneConfermata(Map<String, Object> evento) {
        // Recupera la lista di strumentiIds dal JSON ricevuto
        List<Number> rawIds = (List<Number>) evento.get("strumentiIds");

        // salva la richiesta solo se è prensente una lista di strumenti
        if(rawIds != null && !rawIds.isEmpty()) {
            Long prenotazioneId = ((Number) evento.get("id")).longValue();
            Long salaId = ((Number) evento.get("salaId")).longValue();

            List<Long> strumentiIds = rawIds.stream()
                    .map(Number::longValue)
                    .toList();
            String indirizzoDestinazione = (String) evento.get("indirizzoDestinazione");

            OrdinePreparazione ordine = new OrdinePreparazione(prenotazioneId, salaId, strumentiIds, indirizzoDestinazione);
            ordineRepository.save(ordine);

            System.out.println("Ordine di preparazione salvato! ID: " + ordine.getId() + " | Stato: " + ordine.getStato());
        }
    }
}