package com.cursospring.pedidos.infrastructure.adapter.in.rest.mappers;

import org.springframework.stereotype.Component;

import com.cursospring.pedidos.domain.model.Pedido;
import com.cursospring.pedidos.domain.model.Producto;
import com.cursospring.pedidos.infrastructure.adapter.in.rest.dtos.PedidoResponseDto;

public class PedidoDtoMapper {
	

	   

	    public static PedidoResponseDto toDto(Pedido pedido, Producto producto) {
	        return new PedidoResponseDto(
	            pedido.getIdPedido(),
	            ProductoDtoMapper.toDto(producto),
	            pedido.getUnidades(),
	            pedido.getTotal(),
	            pedido.getFechaPedido());
	    }

	    public static Pedido toDomain(PedidoResponseDto pedidoResponseDto) {
	        return new Pedido(
	            pedidoResponseDto.idPedido(),
	            pedidoResponseDto.producto().codigoProducto(),
	            pedidoResponseDto.unidades(),
	            pedidoResponseDto.total(),
	            pedidoResponseDto.fecha());
	    }


}
