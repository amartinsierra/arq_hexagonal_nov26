package com.pedidos.outbox.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "outbox")
public class OutboxEvent {

    @Id
    private String id;

    private String aggregateId;

    private String eventType;

    
    private String payload;

    private LocalDateTime fechaCreacion;

    private boolean publicado;

    public OutboxEvent() {
    }

    public OutboxEvent(String id, String aggregateId,
                       String eventType, String payload) {

        this.id = id;
        this.aggregateId = aggregateId;
        this.eventType = eventType;
        this.payload = payload;
        this.fechaCreacion = LocalDateTime.now();
        this.publicado = false;
    }

    public String getId() {
        return id;
    }

    public String getAggregateId() {
        return aggregateId;
    }

    public String getEventType() {
        return eventType;
    }

    public String getPayload() {
        return payload;
    }

    public boolean isPublicado() {
        return publicado;
    }

    public void marcarPublicado() {
        this.publicado = true;
    }

	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}

	
    
}