package com.cursoarquitectura.pedidos.application.port.out;

import java.util.List;

import com.cursoarquitectura.pedidos.domain.model.Pedido;

public interface PedidoRepository {
	void savePedido(Pedido con);
	List<Pedido> getAllPedidos();
	void deleteById(int idPedido);
	Pedido findById(int idPedido);
}
