package com.cursospring.aulas.domain.model;

public class Aula {
	private final Integer idAula;
	private final int capacidad;
	private boolean ocupada;
	public Aula(Integer idAula, int capacidad, boolean ocupada) {
		this.idAula = idAula;
		this.capacidad = capacidad;
		this.ocupada = ocupada;
	}
	public boolean isOcupada() {
		return ocupada;
	}
	public void reservar() {
		this.ocupada = true;
	}
	public void liberar() {
		this.ocupada = false;
	}
	public Integer getIdAula() {
		return idAula;
	}
	public int getCapacidad() {
		return capacidad;
	}
	
}
