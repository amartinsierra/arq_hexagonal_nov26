package com.pedidos.outbox.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.pedidos.outbox.dao.OutboxDAO;
import com.pedidos.outbox.dao.PedidoDAO;
import com.pedidos.outbox.model.OutboxEvent;
import com.pedidos.outbox.model.Pedido;
import com.pedidos.outbox.model.PedidoCreado;
import com.pedidos.outbox.model.PedidoRequest;

import jakarta.transaction.Transactional;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;


@Service
public class PedidoService {

    private final PedidoDAO pedidoDAO;
    private final OutboxDAO outboxDAO;
    private final ObjectMapper objectMapper;

    public PedidoService(
            PedidoDAO pedidoDAO,
            OutboxDAO outboxDAO,
            ObjectMapper objectMapper) {

        this.pedidoDAO = pedidoDAO;
        this.outboxDAO = outboxDAO;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public void crearPedido(PedidoRequest request) {

        String idPedido = UUID.randomUUID().toString();

        // Guarda el pedido

        Pedido pedido = new Pedido(
                idPedido,
                request.producto(),
                request.importe(),
                "CREADO"
        );

        pedidoDAO.save(pedido);

        // Creación del evento

        PedidoCreado evento = new PedidoCreado(
                idPedido,
                request.producto(),
                request.importe()
        );

        // Transformación  a JSON para su almacenamiento

        String payload;

        try {
            payload = objectMapper.writeValueAsString(evento);
        } catch (JacksonException e) {
            throw new IllegalStateException(
                    "No se pudo serializar el evento", e);
        }

        

        OutboxEvent outboxEvent = new OutboxEvent(
                UUID.randomUUID().toString(),
                idPedido,
                "PedidoCreado",
                payload
        );
        if(evento.importe().doubleValue()>500) {
        	throw new IllegalArgumentException("Exceso de importe");
        }
        //guarda el evento
        outboxDAO.save(outboxEvent);
    }
}
