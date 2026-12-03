package com.cursospring.pedidos.infrastructure.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.cursospring.pedidos.application.SagaOrchestrator;

@Component
public class ResultadoSagaConsumer {

    private final SagaOrchestrator orchestrator;

    public ResultadoSagaConsumer(SagaOrchestrator orchestrator) {
        this.orchestrator = orchestrator;
    }

    @KafkaListener(topics = "resultado-pago")
    public void recibirResultadoPago(String mensaje) {
        String[] datos = separar(mensaje, 2);
        String idSaga = datos[0];
        String resultado = datos[1];

        if ("PAGO_REALIZADO".equals(resultado)) {
            orchestrator.pagoRealizado(idSaga);
        } else if ("PAGO_RECHAZADO".equals(resultado)) {
            orchestrator.pagoRechazado(idSaga);
        }
    }

    @KafkaListener(topics = "resultado-reserva")
    public void recibirResultadoReserva(String mensaje) {
        String[] datos = separar(mensaje, 2);
        String idSaga = datos[0];
        String resultado = datos[1];

        if ("RESERVA_REALIZADA".equals(resultado)) {
            orchestrator.reservaRealizada(idSaga);
        } else if ("RESERVA_RECHAZADA".equals(resultado)) {
            orchestrator.reservaRechazada(idSaga);
        }
    }

    @KafkaListener(topics = "resultado-devolucion")
    public void recibirResultadoDevolucion(String mensaje) {
        String[] datos = separar(mensaje, 2);
        if ("DEVOLUCION_REALIZADA".equals(datos[1])) {
            orchestrator.devolucionRealizada(datos[0]);
        } else if ("DEVOLUCION_RECHAZADA".equals(datos[1])) {
            orchestrator.devolucionRechazada(datos[0]);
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
