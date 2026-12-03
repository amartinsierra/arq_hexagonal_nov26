package com.cursoarquitectura.pedidos.application.service;

import java.util.List;

import com.cursoarquitectura.pedidos.application.port.in.PedidoUseCase;
import com.cursoarquitectura.pedidos.application.port.out.PedidoRepository;
import com.cursoarquitectura.pedidos.domain.model.Pedido;

import io.micrometer.observation.annotation.Observed;

public class PedidoService implements PedidoUseCase {

	PedidoRepository repository;
	
	public PedidoService(PedidoRepository repository) {
		this.repository = repository;
	}

	@Override
	public boolean altaPedido(Pedido pedido) {
		if(repository.findById(pedido.getIdPedido())==null) {
			repository.savePedido(pedido);
			return true;
		}
		return false;
	}
	

	@Observed(name = "pedido.consultar")
	@Override
	public List<Pedido> recuperarPedidos() {
		return repository.getAllPedidos();
	}

	@Override
	public boolean eliminarPedido(int idPedido) {
		if(repository.findById(idPedido)!=null) {
			repository.deleteById(idPedido);
			return true;
		}
		return false;
	}

}
