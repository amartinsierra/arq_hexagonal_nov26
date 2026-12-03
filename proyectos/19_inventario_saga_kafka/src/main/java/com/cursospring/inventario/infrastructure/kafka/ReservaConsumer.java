package com.cursospring.inventario.infrastructure.kafka;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class ReservaConsumer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final Map<String, String> resultadoReservas = new ConcurrentHashMap<>();

    public ReservaConsumer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "solicitar-reserva")
    public void reservar(String mensaje) {
        String[] datos = separar(mensaje, 2);
        String idSaga = datos[0];
        String producto = datos[1];

        // Simulación: el producto SIN_STOCK no tiene existencias.
        String resultado = resultadoReservas.computeIfAbsent(idSaga,
                id -> "SIN_STOCK".equalsIgnoreCase(producto)
                        ? "RESERVA_RECHAZADA" : "RESERVA_REALIZADA");

        try {
            kafkaTemplate.send("resultado-reserva", idSaga, idSaga + "|" + resultado)
                    .get(10, TimeUnit.SECONDS);
        } catch (Exception e) {
            throw new IllegalStateException("Error publicando resultado de reserva", e);
        }
    }

    private String[] separar(String mensaje, int campos) {
        String[] datos = mensaje.split("\\|", campos);
        if (datos.length != campos) {
            throw new IllegalArgumentException("Mensaje Kafka no válido: " + mensaje);
        }
        return datos;
    }
}
