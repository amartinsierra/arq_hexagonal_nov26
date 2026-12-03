package com.cursoarquitectura.pedidos.application.port.in;

import java.util.List;

import com.cursoarquitectura.pedidos.domain.model.Pedido;

public interface PedidoUseCase {
	boolean altaPedido(Pedido pedido);
	List<Pedido> recuperarPedidos();
	boolean eliminarPedido(int idPedido);
}
