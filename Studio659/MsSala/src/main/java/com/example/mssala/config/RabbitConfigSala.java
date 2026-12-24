package com.example.mssala.config;
import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfigSala {
    public static final String EXCHANGE = "studio659.exchange";
    public static final String QUEUE_SALA_PRENOTAZIONI = "sala.prenotazioni.queue";
    public static final String ROUTING_KEY_PRENOTAZIONE_CONFERMATA = "prenotazione.confermata";

    @Bean
    public TopicExchange studioExchange() {
        return new TopicExchange(EXCHANGE);
    }

    @Bean
    public Queue salaPrenotazioniQueue() {
        return new Queue(QUEUE_SALA_PRENOTAZIONI, true);
    }

    @Bean
    public Binding bindingSalaPrenotazioni(Queue salaPrenotazioniQueue, TopicExchange studioExchange) {
        return BindingBuilder.bind(salaPrenotazioniQueue)
                .to(studioExchange)
                .with(ROUTING_KEY_PRENOTAZIONE_CONFERMATA);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
