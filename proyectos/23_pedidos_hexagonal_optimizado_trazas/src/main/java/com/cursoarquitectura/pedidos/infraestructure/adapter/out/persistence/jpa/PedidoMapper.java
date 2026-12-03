package com.cursoarquitectura.pedidos.infraestructure.adapter.out.persistence.jpa;

import org.springframework.stereotype.Component;

import com.cursoarquitectura.pedidos.domain.model.Pedido;

@Component
public class PedidoMapper {
	public Pedido buildFromEntity(PedidoEntity entity) {
		return new Pedido(entity.getIdPedido(),entity.getCategoria(),entity.getPrecio(),entity.getProducto());
	}
	public PedidoEntity buildFromPedido(Pedido pedido) {
		return new PedidoEntity(pedido.getIdPedido(),pedido.getCategoria(),pedido.getPrecio(),pedido.getProducto());
	}
}
