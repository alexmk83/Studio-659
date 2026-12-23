package com.example.msprenotazione.config;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import unito.taass.studio659.events.RabbitConstants;
/*
* diciamo a spring di creare direttamente su RabbitMQ l'exchange studio659.events
* e di convertire i tuoi oggetti Java in JSON leggibile prima di spedirli
* */
@Configuration
public class RabbitMQConfig{

    @Bean
    public TopicExchange eventsExchange() {
        return new TopicExchange(RabbitConstants.EXCHANGE, true, false);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}