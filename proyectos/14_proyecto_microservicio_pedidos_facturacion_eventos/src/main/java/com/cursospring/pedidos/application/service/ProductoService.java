package com.cursospring.pedidos.application.service;

import java.util.Optional;

import com.cursospring.pedidos.application.usecase.in.ProductoUseCase;
import com.cursospring.pedidos.domain.model.Producto;
import com.cursospring.pedidos.domain.repository.ProductoRepository;

public class ProductoService implements ProductoUseCase {

	private final ProductoRepository productoRepository;
    
    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    

    @Override
    public Optional<Producto> buscarProductoPorCodigo(int codigoProducto) {
        return Optional.of(productoRepository.buscarProducto(codigoProducto)
            .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"))); 
    }

}
