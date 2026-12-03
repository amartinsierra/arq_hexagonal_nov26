package com.cursospring.pedidos.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicsConfig {

    @Bean
    NewTopic solicitarPagoTopic() {
        return TopicBuilder.name("solicitar-pago").partitions(1).replicas(1).build();
    }

    @Bean
    NewTopic resultadoPagoTopic() {
        return TopicBuilder.name("resultado-pago").partitions(1).replicas(1).build();
    }

    @Bean
    NewTopic solicitarReservaTopic() {
        return TopicBuilder.name("solicitar-reserva").partitions(1).replicas(1).build();
    }

    @Bean
    NewTopic resultadoReservaTopic() {
        return TopicBuilder.name("resultado-reserva").partitions(1).replicas(1).build();
    }

    @Bean
    NewTopic solicitarDevolucionTopic() {
        return TopicBuilder.name("solicitar-devolucion").partitions(1).replicas(1).build();
    }

    @Bean
    NewTopic resultadoDevolucionTopic() {
        return TopicBuilder.name("resultado-devolucion").partitions(1).replicas(1).build();
    }
}
