package com.example.msmagazzino.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import unito.taass.studio659.events.RabbitConstants;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE_PRENOTAZIONE_CONFERMATA = "magazzino.prenotazione-confermata";

    @Bean
    public TopicExchange eventsExchange() {
        return new TopicExchange(RabbitConstants.EXCHANGE, true, false);
    }

    @Bean
    public Queue prenotazioneConfermataQueue() {
        return new Queue(QUEUE_PRENOTAZIONE_CONFERMATA, true);
    }

    @Bean
    public Binding prenotazioneConfermataBinding(Queue prenotazioneConfermataQueue, TopicExchange eventsExchange) {
        return BindingBuilder.bind(prenotazioneConfermataQueue)
                .to(eventsExchange)
                .with(RabbitConstants.RK_PRENOTAZIONE_CONFERMATA);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}