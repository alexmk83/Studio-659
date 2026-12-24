package com.example.mstrasporto.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RabbitConfig {

    //exchange è lo smistatore ?
    public static final String EXCHANGE = "studio659.exchange";
    //la coda che accumula i messaggi
    public static final String QUEUE_KIT_PRONTO = "kit.pronto.queue";
    //routingkey è l'etichetta che descrive cosa è successo
    public static final String ROUTING_KEY_KIT_PRONTO = "kit.pronto";


    @Bean
    public TopicExchange studioExchange() {
        return new TopicExchange(EXCHANGE);
    }

    @Bean
    public Queue kitProntoQueue() {
        return new Queue(QUEUE_KIT_PRONTO,true);
    }

    @Bean
    public Binding kitProntoBinding(Queue kitProntoQueue, TopicExchange studioExchange) {
        return BindingBuilder.bind(kitProntoQueue)
                .to(studioExchange)
                .with(ROUTING_KEY_KIT_PRONTO);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }

}