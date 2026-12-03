package com.cursoarquitectura.pedidos.infraestructure.adapter.out.persistence.jpa;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.cursoarquitectura.pedidos.application.port.out.PedidoRepository;
import com.cursoarquitectura.pedidos.domain.model.Pedido;
@Repository
@Primary
public class PedidoAdapterJpa implements PedidoRepository {
	
	PedidoRepositoryJpa pedidoRepositoryJpa;
	PedidoMapper pedidoMapper;
	

	public PedidoAdapterJpa(PedidoRepositoryJpa pedidoRepositoryJpa, PedidoMapper pedidoMapper) {
		this.pedidoRepositoryJpa = pedidoRepositoryJpa;
		this.pedidoMapper = pedidoMapper;
	}

	@Override
	public void savePedido(Pedido con) {
		pedidoRepositoryJpa.save(pedidoMapper.buildFromPedido(con));

	}

	@Override
	public List<Pedido> getAllPedidos() {
		return pedidoRepositoryJpa.findAll().stream()
				.map(pedidoMapper::buildFromEntity)
				.toList();
	}

	@Override
	public void deleteById(int idPedido) {
		pedidoRepositoryJpa.deleteById(idPedido);

	}

	@Override
	public Pedido findById(int idPedido) {
		return pedidoRepositoryJpa.findById(idPedido)
				.map(pedidoMapper::buildFromEntity)
				.orElse(null);
	}

}
