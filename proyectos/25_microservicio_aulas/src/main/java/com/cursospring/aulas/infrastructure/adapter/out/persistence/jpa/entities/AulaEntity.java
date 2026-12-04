package com.cursospring.aulas.infrastructure.adapter.out.persistence.jpa.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="aulas")
public class AulaEntity {
	@Id
	private final Integer idAula;
	private final int capacidad;
	private boolean ocupada;
	public AulaEntity(Integer idAula, int capacidad, boolean ocupada) {
		this.idAula = idAula;
		this.capacidad = capacidad;
		this.ocupada = ocupada;
	}
	public boolean isOcupada() {
		return ocupada;
	}
	public void setOcupada(boolean ocupada) {
		this.ocupada = ocupada;
	}
	public Integer getIdAula() {
		return idAula;
	}
	public int getCapacidad() {
		return capacidad;
	}
	
}
