package com.cursospring.pedidos.infrastructure.adapter.in.rest.dtos;

import java.time.LocalDateTime;

public record PedidoResponseDto(int idPedido,ProductoDto producto,int unidades,double total,LocalDateTime fecha) {
	
}
