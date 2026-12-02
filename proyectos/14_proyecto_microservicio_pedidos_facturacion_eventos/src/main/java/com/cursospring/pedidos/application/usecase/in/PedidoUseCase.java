package com.cursospring.pedidos.application.usecase.in;

import java.util.List;
import java.util.Optional;

import com.cursospring.pedidos.domain.model.Pedido;

public interface PedidoUseCase {
	Optional<Pedido> realizarPedido(Integer codigoProducto,int unidades);
	List<Pedido> recuperarPedidos();
}
