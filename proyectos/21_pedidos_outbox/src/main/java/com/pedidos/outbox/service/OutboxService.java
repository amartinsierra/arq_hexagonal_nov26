package com.pedidos.outbox.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pedidos.outbox.dao.OutboxDAO;
import com.pedidos.outbox.model.OutboxEvent;

@Service
public class OutboxService {

    private final OutboxDAO outboxDAO;

    public OutboxService(OutboxDAO outboxDAO) {
        this.outboxDAO = outboxDAO;
    }

    @Transactional
    public void marcarPublicado(String id) {

        OutboxEvent evento = outboxDAO.findById(id)
                .orElseThrow();

        evento.marcarPublicado();
    }
}