package com.cursospring.pedidos.application.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.cursospring.pedidos.application.event.handler.TransmisorEvent;
import com.cursospring.pedidos.application.integration.event.NotificadorSinStockEvent;
import com.cursospring.pedidos.application.usecase.in.PedidoUseCase;
import com.cursospring.pedidos.application.usecase.out.FacturacionPort;
import com.cursospring.pedidos.domain.event.SinStockEvent;
import com.cursospring.pedidos.domain.model.Pedido;
import com.cursospring.pedidos.domain.model.Producto;
import com.cursospring.pedidos.domain.repository.PedidoRepository;
import com.cursospring.pedidos.domain.repository.ProductoRepository;
import com.cursospring.pedidos.domain.service.DefinirPedidoService;

public class PedidoService implements PedidoUseCase {
	
	PedidoRepository pedidoRepository;
	ProductoRepository productoRepository;
	FacturacionPort facturacionPort;
	NotificadorSinStockEvent notificador;
	public PedidoService(PedidoRepository pedidoRepository, ProductoRepository productoRepository,FacturacionPort facturacionPort,NotificadorSinStockEvent notificador) {
		this.pedidoRepository = pedidoRepository;
		this.productoRepository = productoRepository;
		this.facturacionPort=facturacionPort;
		this.notificador=notificador;
		
	}

	@Override
	public Optional<Pedido> realizarPedido(Integer codigoProducto, int unidades) {
		Optional<Producto> optProducto=productoRepository.buscarProducto(codigoProducto);
		if(optProducto.isEmpty()) {
			throw new IllegalArgumentException("Producto no existente");
		}
		Producto prod=optProducto.get();
		prod.agregarObserver(new TransmisorEvent(notificador));
		DefinirPedidoService definirService=new DefinirPedidoService();
		Pedido temporal=new Pedido(codigoProducto,unidades,null,LocalDateTime.now());
		definirService.configurarPedido(temporal, optProducto.get());
		
		Optional<Pedido> optPedido= pedidoRepository.guardarPedido(temporal);
		facturacionPort.registrarFacturacion(optPedido.get(),optProducto.get());
		return optPedido;
				
	}

	@Override
	public List<Pedido> recuperarPedidos() {
		return pedidoRepository.obtenerPedidos();
	}

}
