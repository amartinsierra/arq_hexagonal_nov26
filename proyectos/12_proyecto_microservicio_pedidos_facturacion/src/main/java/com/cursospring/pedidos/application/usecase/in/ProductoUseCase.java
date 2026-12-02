package com.cursospring.pedidos.application.usecase.in;

import java.util.Optional;

import com.cursospring.pedidos.domain.model.Producto;

public interface ProductoUseCase {
	
    Optional<Producto> buscarProductoPorCodigo(int codigoProducto);

}
