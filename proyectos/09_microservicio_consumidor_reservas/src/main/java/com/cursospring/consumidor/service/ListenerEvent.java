package com.cursospring.consumidor.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.cursospring.consumidor.model.InfoEvent;

@Component
public class ListenerEvent {
	@KafkaListener(topics = "reservaTopic", groupId = "infoGroup")
	public void handle(InfoEvent event) {
		System.out.println("En consumidor spring boot, se recibe curso "+event.curso()+ " con plazas: "+event.disponibles());
	}
}
