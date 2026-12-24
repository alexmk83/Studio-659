package com.example.msmagazzino.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfigMagazzino {

    public static final String EXCHANGE = "studio659.exchange";
    public static final String QUEUE_PRENOTAZIONE_CONFERMATA = "prenotazioni.confermate.queue";
    public static final String ROUTING_KEY_KIT_PRONTO = "kit.pronto";

    @Bean
    public Queue prenotazioneConfermataQueue() {
        return new Queue(QUEUE_PRENOTAZIONE_CONFERMATA, true);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}