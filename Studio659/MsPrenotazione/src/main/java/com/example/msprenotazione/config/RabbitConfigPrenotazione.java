package com.example.msprenotazione.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfigPrenotazione {

    public static final String EXCHANGE = "studio659.exchange";
    public static final String QUEUE_PRENOTAZIONE_CONFERMATA = "prenotazioni.confermate.queue";
    public static final String ROUTING_KEY_PRENOTAZIONE_CONFERMATA = "prenotazione.confermata";

    @Bean
    public TopicExchange studioExchange() {
        return new TopicExchange(EXCHANGE);
    }

    @Bean
    public Queue prenotazioneConfermataQueue() {
        return new Queue(QUEUE_PRENOTAZIONE_CONFERMATA, true);
    }

    @Bean //i parametri vengono passati dal motore di spring, lo puo fare perche prenotazioneConfermataQueue e studioExchange sono dei @Bean
    public Binding bindingPrenotazioneConfermata(Queue prenotazioneConfermataQueue, TopicExchange studioExchange) {
        return BindingBuilder.bind(prenotazioneConfermataQueue)
                .to(studioExchange)
                .with(ROUTING_KEY_PRENOTAZIONE_CONFERMATA);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
