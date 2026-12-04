package com.cursospring.aulas.application.usecase;

public interface AulaUseCase {
	Integer reservarAula(int capacidad);
	Integer cancelarReserva(Integer idAula);
}
