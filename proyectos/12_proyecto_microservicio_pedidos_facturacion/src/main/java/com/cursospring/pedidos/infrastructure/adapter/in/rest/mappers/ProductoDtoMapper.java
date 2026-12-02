package com.cursospring.pedidos.infrastructure.adapter.in.rest.mappers;

import org.springframework.stereotype.Component;

import com.cursospring.pedidos.domain.model.Producto;
import com.cursospring.pedidos.infrastructure.adapter.in.rest.dtos.ProductoDto;


public class ProductoDtoMapper {
	public static ProductoDto toDto(Producto producto) {
        return new ProductoDto(
            producto.getCodigoProducto(),
            producto.getProducto(),
            producto.getPrecio(),
            producto.getStock());
    }

    public static Producto toDomain(ProductoDto productoResponseDto) {
        return new Producto(
            productoResponseDto.codigoProducto(),
            productoResponseDto.nombre(),
            productoResponseDto.precio(),
            productoResponseDto.stock());
    }
}
