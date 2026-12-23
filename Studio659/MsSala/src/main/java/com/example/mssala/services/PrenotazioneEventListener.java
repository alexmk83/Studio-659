package com.example.mssala.services;


import com.example.mssala.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import unito.taass.studio659.events.PrenotazioneConfermataEvent;

@Service
public class PrenotazioneEventListener {

    //stampa un messaggio in console appena arriva un evento nella coda
    @RabbitListener(queues = RabbitMQConfig.QUEUE_PRENOTAZIONE_CONFERMATA)
    public void handlePrenotazioneConfermata(PrenotazioneConfermataEvent event) {
        System.out.println("[MsSala] Ricevuta prenotazione confermata: " + event);

    }
}