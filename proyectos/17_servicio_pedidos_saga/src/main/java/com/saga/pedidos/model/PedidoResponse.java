package com.saga.pedidos.model;

public record PedidoResponse(
	    int idPedido,
	    String estado,
	    String detalle
	) {}