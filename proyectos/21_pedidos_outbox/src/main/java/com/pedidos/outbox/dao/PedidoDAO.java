package com.pedidos.outbox.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pedidos.outbox.model.Pedido;

public interface PedidoDAO extends JpaRepository<Pedido, String> {
}