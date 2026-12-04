package com.cursospring.pedidos.application.integration.event;

import com.cursospring.pedidos.domain.event.SinStockEvent;

public interface NotificadorSinStockEvent {
	void handle(SinStockEvent event);
}
