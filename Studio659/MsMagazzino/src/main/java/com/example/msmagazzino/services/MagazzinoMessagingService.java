package com.example.msmagazzino.services;


import com.example.msmagazzino.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import unito.taass.studio659.events.KitProntoEvent;
import unito.taass.studio659.events.PrenotazioneConfermataEvent;
import unito.taass.studio659.events.RabbitConstants;

@Service
public class MagazzinoMessagingService {

    private final RabbitTemplate rabbitTemplate;

    public MagazzinoMessagingService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE_PRENOTAZIONE_CONFERMATA)
    public void handlePrenotazioneConfermata(PrenotazioneConfermataEvent event) {
        System.out.println("[MsMagazzino] Crea ordine preparazione per: " + event);
    }

    public void pubblicaKitPronto(KitProntoEvent event) {
        rabbitTemplate.convertAndSend(
                RabbitConstants.EXCHANGE,
                RabbitConstants.RK_KIT_PRONTO,
                event
        );
    }
}