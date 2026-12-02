package com.cursospring.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import com.cursospring.pedidos.domain.model.Pedido;

public interface PedidoRepository {
	Optional<Pedido> guardarPedido(Pedido pedido);
	List<Pedido> obtenerPedidos();
}
