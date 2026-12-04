package com.cursospring.aulas.infrastructure.adapter.out.persistence.jpa.dao;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.cursospring.aulas.domain.model.Aula;
import com.cursospring.aulas.domain.repository.AulaRepository;
import com.cursospring.aulas.infrastructure.adapter.out.persistence.jpa.mappers.EntityMapper;
@Repository
public class AulaAdapterJpa implements AulaRepository{
	
	AulaRepositoryJpa aulaRepository;
	
	public AulaAdapterJpa(AulaRepositoryJpa aulaRepository) {
		this.aulaRepository = aulaRepository;
	}

	@Override
	public Optional<Aula> buscarPorId(int id) {
		return aulaRepository.findById(id)
				.map(e->EntityMapper.toDomain(e));
	}

	@Override
	public Optional<Aula> buscarPorDisponibilidad(int capacidad) {
		
		return aulaRepository.findFirstByOcupadaFalseAndCapacidadLessThan(capacidad)
				.map(e->EntityMapper.toDomain(e));
	}

	@Override
	public Integer guardar(Aula aula) {
		return aulaRepository.save(EntityMapper.toEntity(aula)).getIdAula();
	}

}
