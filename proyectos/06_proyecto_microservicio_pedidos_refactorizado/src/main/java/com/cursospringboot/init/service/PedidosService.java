package com.cursospringboot.init.service;

import java.util.List;

import com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.entities.PedidoEntity;

public interface PedidosService {
	List<PedidoEntity> pedidos();
	boolean altaPedido(PedidoEntity pedido);
}
