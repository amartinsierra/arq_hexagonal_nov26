package com.cursospring.pedidos.application;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.cursospring.pedidos.domain.EstadoSaga;
import com.cursospring.pedidos.domain.SagaPedido;
import com.cursospring.pedidos.infrastructure.kafka.SagaPublisher;

@Service
public class SagaOrchestrator {

    private final SagaPublisher publisher;
    private final Map<String, SagaPedido> sagas = new ConcurrentHashMap<>();

    public SagaOrchestrator(SagaPublisher publisher) {
        this.publisher = publisher;
    }

    public SagaPedido iniciar(String producto, double importe) {
        String idSaga = java.util.UUID.randomUUID().toString();
        SagaPedido saga = new SagaPedido(idSaga, producto, importe);
        sagas.put(idSaga, saga);
        publisher.solicitarPago(idSaga, importe);
        return saga;
    }

    public SagaPedido consultar(String idSaga) {
        return sagas.get(idSaga);
    }

    public void pagoRealizado(String idSaga) {
        SagaPedido saga = sagas.get(idSaga);
        if (saga == null || saga.getEstado() != EstadoSaga.PENDIENTE_PAGO) return;

        saga.cambiarEstado(EstadoSaga.PENDIENTE_RESERVA,
                "Pago realizado; esperando la reserva del producto");
        publisher.solicitarReserva(idSaga, saga.getProducto());
    }

    public void pagoRechazado(String idSaga) {
        SagaPedido saga = sagas.get(idSaga);
        if (saga == null || saga.getEstado() != EstadoSaga.PENDIENTE_PAGO) return;

        saga.cambiarEstado(EstadoSaga.CANCELADO, "El pago ha sido rechazado");
    }

    public void reservaRealizada(String idSaga) {
        SagaPedido saga = sagas.get(idSaga);
        if (saga == null || saga.getEstado() != EstadoSaga.PENDIENTE_RESERVA) return;

        saga.cambiarEstado(EstadoSaga.CONFIRMADO,
                "Pago realizado y producto reservado; pedido confirmado");
    }

    public void reservaRechazada(String idSaga) {
        SagaPedido saga = sagas.get(idSaga);
        if (saga == null || saga.getEstado() != EstadoSaga.PENDIENTE_RESERVA) return;

        saga.cambiarEstado(EstadoSaga.PENDIENTE_DEVOLUCION,
                "No se pudo reservar el producto; esperando la devolución del pago");
        publisher.solicitarDevolucion(idSaga, saga.getImporte());
    }

    public void devolucionRealizada(String idSaga) {
        SagaPedido saga = sagas.get(idSaga);
        if (saga == null || saga.getEstado() != EstadoSaga.PENDIENTE_DEVOLUCION) return;

        saga.cambiarEstado(EstadoSaga.CANCELADO,
                "Pago devuelto porque no se pudo reservar el producto");
    }

    public void devolucionRechazada(String idSaga) {
        SagaPedido saga = sagas.get(idSaga);
        if (saga == null || saga.getEstado() != EstadoSaga.PENDIENTE_DEVOLUCION) return;

        saga.cambiarEstado(EstadoSaga.ERROR_DEVOLUCION,
                "No se pudo devolver el pago; requiere intervención");
    }
}
