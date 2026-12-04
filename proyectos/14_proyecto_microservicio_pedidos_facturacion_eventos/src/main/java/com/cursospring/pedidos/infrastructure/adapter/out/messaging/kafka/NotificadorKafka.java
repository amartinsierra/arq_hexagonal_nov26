package com.cursospring.pedidos.infrastructure.adapter.out.messaging.kafka;

import org.springframework.kafka.core.KafkaTemplate;

import com.cursospring.pedidos.application.integration.event.NotificadorSinStockEvent;
import com.cursospring.pedidos.domain.event.SinStockEvent;

public class NotificadorKafka implements NotificadorSinStockEvent {
	KafkaTemplate<String, SinStockEvent> template;
	final String TOPIC_NAME="sinStockTopic";
	@Override
	public void handle(SinStockEvent event) {
		template.send(TOPIC_NAME, event);

	}

}
