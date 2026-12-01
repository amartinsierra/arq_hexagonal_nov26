package com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.cursospring.pedidos.domain.model.Pedido;
import com.cursospring.pedidos.domain.repository.PedidoRepository;
import com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.mapper.MapperEntities;
@Repository
public class PedidoAdapterJpa implements PedidoRepository {
	PedidoRepositoryJpa pedidoRepositoryJpa;
	MapperEntities mapperEntities;
	

	public PedidoAdapterJpa(PedidoRepositoryJpa pedidoRepositoryJpa, MapperEntities mapperEntities) {
		this.pedidoRepositoryJpa = pedidoRepositoryJpa;
		this.mapperEntities = mapperEntities;
	}

	@Override
	public Optional<Pedido> guardarPedido(Pedido pedido) {
		return Optional.of(
				pedidoRepositoryJpa.save(mapperEntities.pedidoToEntity(pedido))
				)
				.map(mapperEntities::entityToPedido);
				
	}

	@Override
	public List<Pedido> obtenerPedidos() {
		return pedidoRepositoryJpa.findAll().stream()
				.map(mapperEntities::entityToPedido)
				.toList();
	}

}
