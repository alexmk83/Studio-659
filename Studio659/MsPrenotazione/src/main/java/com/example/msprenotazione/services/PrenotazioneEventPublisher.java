package com.example.msprenotazione.services;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import unito.taass.studio659.events.PrenotazioneConfermataEvent;
import unito.taass.studio659.events.RabbitConstants;

@Service
public class PrenotazioneEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    public PrenotazioneEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    /* usiamo pubblicaPrenotazioneConfermata(...) richiamambile
     dal servizio delle prenotazioni dopo averla salvata nel db */
    public void pubblicaPrenotazioneConfermata(PrenotazioneConfermataEvent event) {
        rabbitTemplate.convertAndSend(
                RabbitConstants.EXCHANGE,
                RabbitConstants.RK_PRENOTAZIONE_CONFERMATA,
                event
        );
    }
}