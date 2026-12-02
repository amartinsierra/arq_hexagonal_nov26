package com.cursospring.pedidos.domain.repository;

import java.util.Optional;

import com.cursospring.pedidos.domain.model.Producto;

public interface ProductoRepository {
	Optional<Producto> buscarProducto(int codigoProducto);
}
