package com.cursospring.pagos.infrastructure.kafka;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PagoConsumer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final Map<String, String> resultadoCobro = new ConcurrentHashMap<>();
    private final Map<String, String> resultadoDevolucion = new ConcurrentHashMap<>();

    public PagoConsumer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "solicitar-pago")
    public void realizarPago(String mensaje) {
        String[] datos = separar(mensaje, 2);
        String idSaga = datos[0];
        double importe = Double.parseDouble(datos[1]);

        // Simulación: se acepta un importe positivo de hasta 5000 euros.
        String resultado = resultadoCobro.computeIfAbsent(idSaga,
                id -> importe > 0 && importe <= 5000 ? "PAGO_REALIZADO" : "PAGO_RECHAZADO");

        publicar("resultado-pago", idSaga, idSaga + "|" + resultado);
    }

    @KafkaListener(topics = "solicitar-devolucion")
    public void devolverPago(String mensaje) {
        String[] datos = separar(mensaje, 2);
        String idSaga = datos[0];
        double importe = Double.parseDouble(datos[1]);

        // En este ejemplo, la devolución se simula si el cobro previo fue correcto.
        String resultado = resultadoDevolucion.computeIfAbsent(idSaga, id -> {
            String cobro = resultadoCobro.get(idSaga);
            return "PAGO_REALIZADO".equals(cobro) && importe > 0
                    ? "DEVOLUCION_REALIZADA" : "DEVOLUCION_RECHAZADA";
        });

        publicar("resultado-devolucion", idSaga, idSaga + "|" + resultado);
    }

    private void publicar(String topico, String clave, String mensaje) {
        try {
            kafkaTemplate.send(topico, clave, mensaje).get(10, TimeUnit.SECONDS);
        } catch (Exception e) {
            throw new IllegalStateException("Error publicando en " + topico, e);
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
