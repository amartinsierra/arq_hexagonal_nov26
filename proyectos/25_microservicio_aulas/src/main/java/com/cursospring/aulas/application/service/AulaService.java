package com.cursospring.aulas.application.service;

import com.cursospring.aulas.application.usecase.AulaUseCase;
import com.cursospring.aulas.domain.model.Aula;
import com.cursospring.aulas.domain.repository.AulaRepository;

public class AulaService implements AulaUseCase {
	AulaRepository aulaRepository;
	
	public AulaService(AulaRepository aulaRepository) {
		this.aulaRepository = aulaRepository;
	}

	@Override
	public Integer reservarAula(int capacidad) {
		var result=aulaRepository.buscarPorDisponibilidad(capacidad);
		if(result.isPresent()) {
			Aula aula=result.get();
			aula.reservar();
			return aulaRepository.guardar(aula);
			
		}
		throw new IllegalArgumentException("Aula no disponible");
	}

	@Override
	public Integer cancelarReserva(Integer idAula) {
		var result=aulaRepository.buscarPorId(idAula);
		if(result.isPresent()) {
			Aula aula=result.get();
			aula.liberar();
			return aulaRepository.guardar(aula);
		}
		throw new IllegalArgumentException("Aula no disponible");
	}

}
