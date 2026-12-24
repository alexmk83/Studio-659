package com.example.mstrasporto.listener;
import com.example.mstrasporto.config.RabbitConfig;
import com.example.mstrasporto.entity.Consegna;
import com.example.mstrasporto.repository.ConsegnaRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Component
public class kitProntoListener {

    private final ConsegnaRepository consegnaRepository;

    public kitProntoListener(ConsegnaRepository consegnaRepository) {
        this.consegnaRepository = consegnaRepository;
    }

    //messaggi in arrivo nella coda kit.pronto.queue
    @RabbitListener(queues = RabbitConfig.QUEUE_KIT_PRONTO)
    public void onKitPronto(Map<String, Object> evento) {
        //estrae gli ID dal JSON mandato da MsMagazzino
        Long prenotazioneId = ((Number) evento.get("prenotazioneId")).longValue();
        Long salaId = ((Number) evento.get("salaId")).longValue();

        //nell'evento mandiamo una lista di strumenti
        List<?> rawIds = (List<?>) evento.get("strumentiIds");
        Long strumentoId = (rawIds != null && !rawIds.isEmpty())
                ? ((Number) rawIds.get(0)).longValue()
                : null;
        String indirizzoDestinazione = (String) evento.get("indirizzoDestinazione");

        Consegna consegna = new Consegna(
                prenotazioneId,
                salaId,
                strumentoId,
                indirizzoDestinazione,
                LocalDateTime.now()
        );
        consegnaRepository.save(consegna);

        System.out.println("Nuova consegna creata! ID: " + consegna.getId() + " | Stato: " + consegna.getStato());
    }
}
