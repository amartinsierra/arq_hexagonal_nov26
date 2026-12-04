package com.cursospring.pedidos.domain.event;

public interface SinStockObserver {
	void handle(SinStockEvent event);
}
