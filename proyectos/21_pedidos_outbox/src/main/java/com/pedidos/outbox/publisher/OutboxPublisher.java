package com.pedidos.outbox.publisher;

import java.util.List;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.pedidos.outbox.dao.OutboxDAO;
import com.pedidos.outbox.model.OutboxEvent;
import com.pedidos.outbox.service.OutboxService;

@Component
public class OutboxPublisher {

    private final OutboxDAO outboxDAO;
    private final OutboxService outboxService;

    private final KafkaTemplate<String, String> kafkaTemplate;

    public OutboxPublisher(
            OutboxDAO outboxDAO,
            OutboxService outboxService,
            KafkaTemplate<String, String> kafkaTemplate) {

        this.outboxDAO = outboxDAO;
        this.outboxService = outboxService;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Scheduled(fixedDelay = 2000)
    public void publicarEventos() {

        // Eventos pendientes

        List<OutboxEvent> eventos =
                outboxDAO.findByPublicadoFalseOrderByFechaCreacionAsc();

        // Publicación

        for (OutboxEvent evento : eventos) {

            try {

                kafkaTemplate.send(
                        "pedidos",
                        evento.getAggregateId(),
                        evento.getPayload()
                ).get();

                

                outboxService.marcarPublicado(evento.getId());

                System.out.println(
                        "Evento publicado: " + evento.getEventType()
                );

            } catch (Exception e) {

                System.out.println(
                        "Error publicando evento: " + evento.getId()
                );
            }
        }
    }
}