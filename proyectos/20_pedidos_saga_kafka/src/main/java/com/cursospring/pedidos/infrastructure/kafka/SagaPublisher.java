package com.cursospring.pedidos.infrastructure.kafka;

import java.util.concurrent.TimeUnit;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class SagaPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public SagaPublisher(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void solicitarPago(String idSaga, double importe) {
        publicar("solicitar-pago", idSaga, idSaga + "|" + importe);
    }

    public void solicitarReserva(String idSaga, String producto) {
        publicar("solicitar-reserva", idSaga, idSaga + "|" + producto);
    }

    public void solicitarDevolucion(String idSaga, double importe) {
        publicar("solicitar-devolucion", idSaga, idSaga + "|" + importe);
    }

    private void publicar(String topico, String clave, String mensaje) {
        try {
            kafkaTemplate.send(topico, clave, mensaje).get(10, TimeUnit.SECONDS);
        } catch (Exception e) {
            throw new IllegalStateException("No se pudo publicar en Kafka: " + topico, e);
        }
    }
}
