package com.cursospring.pedidos.application.event.handler;

import com.cursospring.pedidos.application.integration.event.NotificadorSinStockEvent;
import com.cursospring.pedidos.domain.event.SinStockEvent;
import com.cursospring.pedidos.domain.event.SinStockObserver;

public class TransmisorEvent implements SinStockObserver {
	NotificadorSinStockEvent notificador;
	

	public TransmisorEvent(NotificadorSinStockEvent notificador) {
		super();
		this.notificador = notificador;
	}


	@Override
	public void handle(SinStockEvent event) {
		this.notificador.handle(event);

	}

}
