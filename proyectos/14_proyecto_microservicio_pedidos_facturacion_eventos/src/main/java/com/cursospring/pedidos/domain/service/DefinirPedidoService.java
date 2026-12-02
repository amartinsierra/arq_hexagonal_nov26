package com.cursospring.pedidos.domain.service;

import com.cursospring.pedidos.domain.model.Pedido;
import com.cursospring.pedidos.domain.model.Producto;

public class DefinirPedidoService {
	public void configurarPedido(Pedido pedido,Producto producto) {
		pedido.establecerTotal(producto.getPrecio());
		producto.actualizarStock(pedido.getUnidades());
	}
}
