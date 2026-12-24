package com.example.mssala.listener;

import com.example.mssala.config.RabbitConfigSala;
import com.example.mssala.entity.AccessoSala;
import com.example.mssala.repository.AccessoSalaRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;

@Component
public class PrenotazioneListener {

    private final AccessoSalaRepository accessoSalaRepository;

    public PrenotazioneListener(AccessoSalaRepository accessoSalaRepository) {
        this.accessoSalaRepository = accessoSalaRepository;
    }

    @RabbitListener(queues = RabbitConfigSala.QUEUE_SALA_PRENOTAZIONI)
    public void onPrenotazioneConfermata(Map<String, Object> evento) {
        Long prenotazioneId = ((Number) evento.get("id")).longValue();
        Long salaId = ((Number) evento.get("salaId")).longValue();
        String codiceAccesso = (String) evento.get("codiceAccesso");
        LocalDateTime inizio = LocalDateTime.parse(evento.get("dataOraInizio").toString());
        LocalDateTime fine = LocalDateTime.parse(evento.get("dataOraFine").toString());

        AccessoSala accesso = new AccessoSala(salaId, prenotazioneId, codiceAccesso, inizio, fine);
        accessoSalaRepository.save(accesso);

        System.out.println("Sala " + salaId + " segnata come OCCUPATA | Codice accesso: " + codiceAccesso);
    }
}