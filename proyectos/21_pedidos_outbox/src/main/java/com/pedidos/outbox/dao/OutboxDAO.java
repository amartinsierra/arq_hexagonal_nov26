package com.pedidos.outbox.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pedidos.outbox.model.OutboxEvent;

public interface OutboxDAO extends JpaRepository<OutboxEvent, String> {

	List<OutboxEvent> findByPublicadoFalseOrderByFechaCreacionAsc();
}