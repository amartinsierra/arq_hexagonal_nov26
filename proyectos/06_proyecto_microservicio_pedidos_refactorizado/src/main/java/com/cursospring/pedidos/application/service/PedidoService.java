package com.cursospring.pedidos.application.service;

import java.util.List;
import java.util.Optional;

import com.cursospring.pedidos.application.usecase.in.PedidoUseCase;
import com.cursospring.pedidos.domain.model.Pedido;
import com.cursospring.pedidos.domain.model.Producto;
import com.cursospring.pedidos.domain.repository.PedidoRepository;
import com.cursospring.pedidos.domain.repository.ProductoRepository;
import com.cursospring.pedidos.domain.service.DefinirPedidoService;

public class PedidoService implements PedidoUseCase {
	
	PedidoRepository pedidoRepository;
	ProductoRepository productoRepository;

	@Override
	public Optional<Pedido> realizarPedido(Integer codigoProducto, int unidades) {
		Optional<Producto> optProducto=productoRepository.buscarProducto(codigoProducto);
		if(optProducto.isEmpty()) {
			throw new IllegalArgumentException("Producto no existente");
		}
		DefinirPedidoService definirService=new DefinirPedidoService();
		Pedido temporal=new Pedido(codigoProducto,unidades,null,null);
		definirService.configurarPedido(temporal, optProducto.get());
		return pedidoRepository.guardarPedido(temporal);
				
	}

	@Override
	public List<Pedido> recuperarPedidos() {
		return pedidoRepository.obtenerPedidos();
	}

}
