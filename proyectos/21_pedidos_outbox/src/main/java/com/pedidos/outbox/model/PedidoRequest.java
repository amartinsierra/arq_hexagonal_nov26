package com.pedidos.outbox.model;

import java.math.BigDecimal;

public record PedidoRequest(
	    String producto,
	    BigDecimal importe
	) {}