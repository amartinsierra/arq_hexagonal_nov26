package com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.dao;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.cursospring.pedidos.domain.model.Producto;
import com.cursospring.pedidos.domain.repository.ProductoRepository;
import com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.mapper.MapperEntities;
@Repository
public class ProductoAdapterJpa implements ProductoRepository {
	ProductoRepositoryJpa productoJpa;
	MapperEntities mapper;
	
	public ProductoAdapterJpa(ProductoRepositoryJpa productoJpa, MapperEntities mapper) {
		super();
		this.productoJpa = productoJpa;
		this.mapper = mapper;
	}

	@Override
	public Optional<Producto> buscarProducto(int codigoProducto) {
		return productoJpa.findById(codigoProducto)
				.map(mapper::entityToProducto);
	}

}
