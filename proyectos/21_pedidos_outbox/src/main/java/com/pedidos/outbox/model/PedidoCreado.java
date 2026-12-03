package com.pedidos.outbox.model;

import java.math.BigDecimal;

public record PedidoCreado(
	    String idPedido,
	    String producto,
	    BigDecimal importe
	) {}
